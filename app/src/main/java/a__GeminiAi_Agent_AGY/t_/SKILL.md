---
name: t_
description: Automatically searches for, identifies, and fixes TODO comments in the active codebase. Includes dispatch capabilities.
---

# Skill - Fix TODOs (t_)

This skill instructs the assistant on how to automatically search for, identify, and fix `TODO` comments in the active codebase, and display a list of changed files at the end of the explanations.

Additionally, this skill supports the **`t_models`** sub-trigger, which automatically adds `appDatabase.kt` and the `Models` package to the active restricted context before proceeding with the standard steps.

If **`t_a_`** (or tagged pattern format **`t_<tag>_`**, ex: `t_a_`, `t_b_`, `t_c_`, `t_ TODO <a>`) is triggered, the assistant will specifically filter, isolate, and fix **ONLY** the targeted TODO tagged with that identifier (e.g. `//<-- \n //TODO(a): ...` or `//TODO(a): ...`) along with all its associated relative/chained TODOs (e.g. `//TODO(2.C Relative Au Todo(a): ...`), strictly ignoring and leaving untouched any other TODOs in the codebase.

If **`t_ai`** (or **`t_agy`**) is triggered, the assistant will specifically search for, identify, and fix TODOs located inside the reference directory **`r_aa__GeminiAi_Agent_AGY`** (`app/src/main/java/a__GeminiAi_Agent_AGY`).

If **`t_usage`** is triggered, the assistant will also compute and display the percentage and amount of model tokens consumed so far, and what remains in the current session (out of the calibrated 200,000 token limit) at the end of the execution report.

If **`t_fast`** (ou format tagué **`t_fast_<tag>`**, ex: `t_fast_az`, `t_fast_b`) is triggered, the assistant activates **Fast Fix Mode** and applies the following strict constraints throughout the entire execution (scan + fix + report):

- **Si `t_fast_<tag>` est utilisé** : extraire le `<tag>` (ex: `az` depuis `t_fast_az`) et scanner **uniquement** les TODOs correspondant à `//TODO(<tag>):` et leurs relatifs `Relative Au Todo(<tag>)`, exactement comme `t_a_` mais avec les contraintes de vitesse ci-dessous. Ignorer tous les autres TODOs.
- **Si `t_fast` seul est utilisé** : scanner tous les TODOs standards (sans filtre de tag).

Contraintes Fast Fix appliquées dans les deux cas :
1. **Scan unique immédiat** : lancer un seul scan `Get-ChildItem | Select-String` avec `WaitMsBeforeAsync=25000`. Ne jamais relancer un second scan.
2. **Lecture ciblée uniquement** : lire uniquement une fenêtre de ±25 lignes autour de chaque TODO (`StartLine = todoLine - 25`, `EndLine = todoLine + 25`). Jamais de lecture de fichier complet.
3. **Zéro recherche de callers ou fichiers annexes** : ne chercher aucun caller, aucun ViewModel, aucun Model, aucun fichier lié — sauf si le TODO le mentionne **explicitement par nom**.
4. **Fix direct sans analyse** : ne pas expliquer le problème avant le fix. Passer directement à l'implémentation dès la lecture du TODO.
5. **Une seule tentative `edit_file`** : si `edit_file` échoue, basculer immédiatement sur PowerShell `ReadAllLines`/`WriteAllLines`. Ne pas retenter `edit_file`.
6. **Préservation stricte du code adjacent** : lors de la suppression des marqueurs `//<--` et `//TODO(...)`, ne jamais supprimer ni modifier les lignes de code voisines (`Row(`, `Button(`, `onClick = ...`, `}`). Toujours conserver intactes les lignes avant/après le TODO dans `Replacement` et vérifier l'équilibre des accolades/parenthèses.
7. **Rapport final ultra-court** : uniquement la liste des fichiers modifiés avec liens, sans explication.
8. **Interruption/reprise** : si `contin` est reçu, vérifier via `Select-String` les marqueurs TODO restants avant tout nouveau fix pour éviter les doubles applications.

If **`t_low`** is triggered, the assistant activates **Ultra Token-Economy Mode** and applies the following strict constraints throughout the entire execution (scan + fix + report):
1. **Scan unique** : lancer un seul `Get-ChildItem | Select-String` avec `WaitMsBeforeAsync=25000`. Ne jamais relancer un second scan.
2. **Zéro lecture complète** : ne jamais lire un fichier entier. Toujours utiliser `read_file(StartLine, EndLine)` avec une fenêtre de ±40 lignes autour du TODO uniquement.
3. **Pas de grep de callers** : interdiction d'utiliser `Select-String -Context` pour chercher les appelants ou les usages d'un composant.
4. **Pas de recherche de fichiers annexes** : ne pas rechercher de modèles, repos, ViewModels ou fichiers liés sauf si le TODO les mentionne explicitement par nom.
5. **Pas d'explication intermédiaire** : aucun bloc de texte d'analyse ou de diagnostic entre le scan et le fix. Passer directement au fix.
6. **Rapport final ultra-court** : uniquement la liste des fichiers modifiés avec liens, sans aucune explication du changement.
7. **Résolution du chemin par PowerShell si `edit_file` échoue** : en cas d'échec de `edit_file` (target not found), utiliser immédiatement la stratégie PowerShell par index de lignes (`ReadAllLines` + `WriteAllLines`). Ne jamais retenter `edit_file` plus d'une fois.
8. **Dump 0-based avant tout PowerShell** : avant toute modification PowerShell par index, toujours afficher les lignes cibles avec `for ($i=X; $i -le Y; $i++) { Write-Host "$i : $($lines[$i])" }` pour confirmer les indices exacts.
9. **Script PowerShell avec heredoc pour le contenu Kotlin** : si le contenu à injecter contient des guillemets, des caractères arabes ou des accolades Kotlin, le stocker dans un fichier patch via `@' ... '@` (here-string PowerShell) et le relire avec `ReadAllLines` avant injection — ne jamais l'écrire inline dans le script.
10. **Interruption/reprise** : si le stream est interrompu (`contin` reçu), vérifier d'abord l'état réel du fichier (marqueurs TODO restants via `Select-String`) avant de relancer un fix pour éviter les doubles applications.

If **`>clientApp`** or **`>ca`** is triggered, the assistant will automatically redirect and execute the **Client JetPack Fix TODOs & Coding Patterns (t_appClient_chain_todo)** skill to inspect relative/chained TODOs and search coding patterns or files in the external client codebase.

**Central Dispatcher & Priority Override Capability**: If a `TODO` comment contains `v_u` (or `v_u_`), do NOT resolve any TODOs; immediately redirect and automatically execute the **`v_u`** skill (detecting uncommitted files and copying them to clipboard and hist_copie.md). If a `TODO` comment contains a trigger phrase for another custom skill (e.g., `TODO: log_`, `TODO: sem_`, `TODO: con_c`, `TODO: cop_`, `TODO: room_d`), the assistant must automatically chain and execute the corresponding custom skill's steps on that file/package, rather than applying a manual code fix.

---

## Trigger Phrases
- "t_"
- "t_a_"
- "t_<tag>_" (ex: "t_b_", "t_c_", "t_ TODO <tag>")
- "t_ai"
- "t_agy"
- "t_models"
- "t_usage"
- ">clientApp"
- ">ca"
- "fix_todo"
- "fix_todos"
- "t_regle_sub_todos"
- "t_low"
- "t_fast"
- "t_fast_<tag>" (ex: "t_fast_az", "t_fast_b")

---

## Steps to Execute

### When "t_a_" (ou format tagué "t_<tag>_" / "t_ TODO <tag>") is triggered:

#### 1. Targeted Scan for the Specific Tag
Extract the targeted identifier `<tag>` (e.g., `a` from `t_a_` or `t_ TODO a`).
Scan exclusively for:
1. The main tagged TODO: `//\s*TODO\s*\(\s*<tag>\s*\)` (which is typically marked with `//<--` as in `//<-- \n //TODO(a): ...`).
2. Its associated relative/chained TODOs: `Relative\s+Au\s+Todo\s*\(\s*<tag>\s*\)` (e.g., `//TODO(2.C Relative Au Todo(a): ...`).

```powershell
Get-ChildItem -Recurse -Include "*.kt","*.java","*.xml","*.md" "<project_root>\app\src\main" `
  | Select-String -Pattern "//\s*TODO\s*\(\s*<tag>\s*\)|Relative\s+Au\s+Todo\s*\(\s*<tag>\s*\)" `
  | Where-Object { $_.Line -notmatch "//TODO\(1 De branche A regle apre\):" } `
  | Select-Object Filename, LineNumber, Line | Format-Table -AutoSize -Wrap
```
*(Exemple concret pour `t_a_` : pattern `//\s*TODO\s*\(\s*a\s*\)|Relative\s+Au\s+Todo\s*\(\s*a\s*\)`)*

#### 2. Strict Isolation & Targeted Fix
- **STRICT RESTRICTION**: Resolve and remove **ONLY** the specified tagged TODO (`TODO(<tag>)` and its `//<--` marker) and its chained relatives (`TODO(... Relative Au Todo(<tag>)...)`).
- **DO NOT TOUCH** any other TODO comments in the project (such as `TODO(1)`, `TODO(2)`, etc.). They must remain completely untouched.
- Proceed to implement the required changes for this chain, clean up the markers and comments of this chain only, and display the final report.

### When "t_models" is triggered:

#### 1. Add appDatabase.kt and Models packages to Context (cwa_)
Automatically invoke the context addition (`cwa_`) rules for the following packages:
- **`AppDatabase`** (Package: `com.example.light_app_controles.Modules.Base.SQL.Daos`)
- **`Models`** (Package: `EntreApps.Shared.Models`)

Generate and append the folder rules to [.antigravityignore](file:///C:/Users/Abou%20Mohamed/AndroidStudioProjects/Light_App_Controles/.antigravityignore) and [.geminiignore](file:///C:/Users/Abou%20Mohamed/AndroidStudioProjects/Light_App_Controles/.geminiignore):

```text
# Added via t_models (com.example.light_app_controles.Modules.Base.SQL.Daos)
!app/
!app/src/
!app/src/main/
!app/src/main/java/
!app/src/main/java/com/
!app/src/main/java/com/example/
!app/src/main/java/com/example/light_app_controles/
!app/src/main/java/com/example/light_app_controles/Modules/
!app/src/main/java/com/example/light_app_controles/Modules/Base/
!app/src/main/java/com/example/light_app_controles/Modules/Base/SQL/
!app/src/main/java/com/example/light_app_controles/Modules/Base/SQL/Daos/
!app/src/main/java/com/example/light_app_controles/Modules/Base/SQL/Daos/**

# Added via t_models (EntreApps.Shared.Models)
!app/
!app/src/
!app/src/main/
!app/src/main/java/
!app/src/main/java/EntreApps/
!app/src/main/java/EntreApps/Shared/
!app/src/main/java/EntreApps/Shared/Models/
!app/src/main/java/EntreApps/Shared/Models/**
```

#### 2. Execute standard TODO fixing
Proceed directly to the standard steps below to locate and fix TODOs.

### When "t_usage" is triggered:

#### 1. Calculate and Report Token Usage
At the end of the standard execution steps, estimate the total token count of the current conversation (using the transcript file size `transcript_full.jsonl` size in bytes / 4 + system context overhead of ~15,000 tokens) and calculate what percentage of the calibrated 200,000 token limit this represents. Output both the consumed token percentage and amount, as well as the remaining token amount and percentage prominently at the end of the report.

### When ">clientApp" or ">ca" is triggered:

#### 1. Dispatch to Client JetPack Fix TODOs & Coding Patterns Skill
Immediately redirect execution to the **Client JetPack Fix TODOs & Coding Patterns (t_appClient_chain_todo)** skill. Run its steps to locate outstanding relative/chained TODOs in the client codebase, search coding patterns or files, apply fixes, and report success. Do not execute the standard local codebase TODO steps.

### When "t_ai" (or "t_agy") is triggered:

#### 1. Target the a__GeminiAi_Agent_AGY Directory
Le répertoire cible est toujours :
`<project_root>\app\src\main\java\a__GeminiAi_Agent_AGY`
(= `D:\AndroidStudioProjects\ClientJetPack\app\src\main\java\a__GeminiAi_Agent_AGY` sur le workspace actif)

*Méthode de Scan Rapide — 2 passes filtrées :*

**Passe 1 — Fichiers code actifs (`.kt`, `.java`, `.xml`) :**
```powershell
Get-ChildItem -Recurse -Include "*.kt","*.java","*.xml" "D:\AndroidStudioProjects\ClientJetPack\app\src\main\java\a__GeminiAi_Agent_AGY" |
  Select-String -Pattern "//\s*TODO|<!--\s*TODO" |
  Select-Object Filename, LineNumber, Line | Format-Table -AutoSize -Wrap
```

**Passe 2 — Fichiers non-code (`.md`, `.py`, `.txt`, `.bat`), en excluant SKILL.md et dossiers References/Examples :**
```powershell
Get-ChildItem -Recurse -Include "*.md","*.py","*.txt","*.bat" "D:\AndroidStudioProjects\ClientJetPack\app\src\main\java\a__GeminiAi_Agent_AGY" |
  Where-Object {
    $_.Name -ne "SKILL.md" -and
    $_.FullName -notmatch "\\References\\" -and
    $_.FullName -notmatch "\\Examples\\"
  } |
  Select-String -Pattern "//\s*TODO|#\s*TODO|<!--\s*TODO" |
  Select-Object Filename, LineNumber, Line | Format-Table -AutoSize -Wrap
```

**Règles de filtrage des résultats :**
- Ignorer les lignes dont le contenu est une description de skill (phrases longues en prose).
- Ne retenir que les TODOs qui ressemblent à des **actions concrètes** (ex: `//TODO(1): ...`).
- Nettoyer les marqueurs `//<--` et lignes temporaires dans les fichiers non-code après résolution.

#### 2. Fix + Sync vers le skill global correspondant

Après avoir résolu un TODO dans un fichier de `a__GeminiAi_Agent_AGY`, **synchroniser automatiquement le même fix vers les fichiers skill globaux miroirs**.

**Règle de résolution du miroir global :**
Pour chaque fichier AGY modifié (`a__GeminiAi_Agent_AGY/<Section>/<skill_name>/SKILL.md`), construire les 2 chemins globaux :
- `C:\Users\Abou Mohamed\.gemini\antigravity-cli\skills\<Section>\<skill_name>\SKILL.md`
- `C:\Users\Abou Mohamed\.gemini\config\skills\<Section>\<skill_name>\SKILL.md`

**Étapes de synchronisation :**
1. Identifier le chemin relatif `<Section>/<skill_name>` du fichier AGY modifié.
2. Construire les 2 chemins globaux.
3. Vérifier leur existence (`Test-Path`).
4. Si existants → appliquer le **même fix** (`replace_file_content`) sur chacun.
5. Si non existants → signaler dans le rapport final sans bloquer.

Proceed directly with the standard steps to analyze, fix the TODOs found in `a__GeminiAi_Agent_AGY`, and remove the TODO comments without compiling.

---

### Standard Steps to Execute:

**Filtre des TODOs différés (De branche A regle apre)** :
- Si le trigger utilisé est le standard `t_` (ou tout autre trigger différent de `t_regle_sub_todos`), **ignorer** et ne pas afficher ni résoudre les TODOs contenant le motif `//TODO(1 De branche A regle apre):` (ou toute variante de cette forme indiquant un traitement différé).
- Si le trigger utilisé est `t_regle_sub_todos`, inclure et résoudre ces TODOs spécifiques.

Pour lister les TODOs applicables selon le cas, exécuter la commande PowerShell appropriée.
**RÈGLE OBLIGATOIRE — Scan Synchrone** : La commande PowerShell de scan TODO (`Get-ChildItem | Select-String ...`) doit TOUJOURS être lancée avec un `WaitMsBeforeAsync` suffisamment élevé (minimum 20000 ms) pour garantir qu'elle se termine de manière synchrone, sans être envoyée en tâche de fond. Ne jamais lancer ce scan en background ni utiliser `manage_task`.

**RÈGLE OBLIGATOIRE — Lecture de la sortie complète du scan** : Si la commande de scan retourne `The tool's output was truncated`, lire immédiatement le fichier de sortie complet via `read_file` sur le chemin indiqué dans la réponse (`.system_generated/steps/<N>/output.txt`) avant de continuer. Ne jamais travailler sur une liste tronquée.

*Pour une recherche standard (excluant les TODOs différés et les fichiers `.md`) :*
```powershell
Get-ChildItem -Recurse -Include "*.kt","*.java","*.xml" "<project_root>\app\src\main" `
  | Select-String -Pattern "//\s*TODO|<!--\s*TODO" `
  | Where-Object { $_.Line -notmatch "//TODO\(1 De branche A regle apre\):" } `
  | Select-Object Filename, LineNumber, Line | Format-Table -AutoSize -Wrap
```

> [!NOTE] Les fichiers `.md` sont exclus du scan standard pour éviter les faux positifs provenant des fichiers SKILL.md et des fichiers de documentation dans `skill_agent/`. Si des TODOs dans des fichiers `.md` doivent être inspectés, les ajouter explicitement : `-Include "*.kt","*.java","*.xml","*.md"`.

*Pour le trigger `t_regle_sub_todos` (incluant uniquement ou également ces TODOs) :*
```powershell
Get-ChildItem -Recurse -Include "*.kt","*.java","*.xml" "<project_root>\app\src\main" `
  | Select-String -Pattern "//TODO\(1 De branche A regle apre\):" `
  | Select-Object Filename, LineNumber, Line | Format-Table -AutoSize -Wrap
```

**Workspace Detection Rule**: Use the **active workspace root** as `<project_root>`:
- If the user's active workspace is `d:\AndroidStudioProjects\ClientJetPack`, use that path.
- Otherwise, fall back to `C:\Users\Abou Mohamed\AndroidStudioProjects\Light_App_Controles`.
- The path is always declared in the conversation metadata (`Additional metadata > active workspaces`).

**Pattern note**: Use `//\s*TODO|<!--\s*TODO` (not just `TODO`) to avoid false positives
from method names like `toDouble()`, `toString()`, `toDoubleOrNull()`, and file references.

### 1.1. Chained & Relative Multi-File TODOs (Traitement des Chaînes de TODOs)
- **Détection des Chaînes Relatives** : Les TODOs peuvent être répartis sur plusieurs fichiers et reliés entre eux par des pointeurs :
  - Un déclencheur ou action UI : `//Todo(1): fai t que si >>` avec un marqueur `//<--`.
  - Une condition ou modèle sous-jacent : `//(Todo 2.C Relative Au Todo(1): ... >> == true au click de ...`.
  - Une destination de navigation ou logique de référence : `//TODO(3.C Relative Au Todo(2): ... au ici Screen_NewProtoPattern.Compact_Presentoire_App_Produits_FragID4`.
- **Analyse et Intégration Holistique** : Ne jamais traiter un TODO relatif de manière isolée. L'assistant doit lire et recouper l'ensemble des maillons de la chaîne pour en déduire la logique métier complète avant d'écrire le code.
- **TODO Relatif Vide ou Laconique — Extraction Obligatoire du Coding Pattern de Référence** :
  - **Détection** : Si un TODO relatif ne contient pas de consignes textuelles détaillées ou est laconique/vide (ex: `//TODO(2.C Relative Au Todo(x):` sans corps de texte, ou contenant simplement `//... comme ici`, `//<--`, etc.), cela signifie que **le fichier où réside ce TODO relatif sert de modèle et de référence architecturale (Coding Pattern)**.
  - **Action Obligatoire de l'IA** :
    1. **Lire le fichier hébergeant le TODO relatif** : inspecter le bloc de code environnant (la fonction parente, le composant, les imports, l'enchaînement d'actions et la gestion d'erreurs).
    2. **Extraire le Coding Pattern de référence** : analyser précisément les patterns utilisés dans ce fichier (ex: validation et contrôle des paramètres avant exécution comme `phone.isNotBlank()`, toasts d'avertissement ou de confirmation, ouverture avec visualiseur comme `openPdfWithViewer`, méthodes spécifiques d'envoi ou d'intent comme `sharePdfViaWhatsAppBusiness`, etc.).
    3. **Prendre en compte et appliquer fidèlement ces patterns** : l'IA doit impérativement reproduire et respecter ce pattern de coding lors de l'écriture du code de résolution pour le TODO principal.
- **Gestion Obligatoire des Imports** : Lors de l'implémentation de symboles référencés dans d'autres fichiers (ex: `Screen_NewProtoPattern`, `ActiveCentralValues`, `AppType`), toujours vérifier et ajouter les imports explicites nécessaires dans le fichier cible s'ils sont absents.
- **Nettoyage Synchronisé des Marqueurs** : Une fois la fonctionnalité implémentée, supprimer l'intégralité des commentaires TODO et marqueurs associés (`//<--`, `//<-`, `//Todo(1)...`, `//TODO(2.C...`, `//TODO(3.C...`) sur **tous** les fichiers de la chaîne.

### 1.2. Token Economy — Lecture Ciblée des Fichiers

**RÈGLE OBLIGATOIRE** : Minimiser les tokens consommés lors de l'analyse des fichiers.

#### A. Pré-scan avant lecture complète
Pour tout fichier > 150 lignes, avant de le lire en entier, exécuter un `Select-String` ciblé pour confirmer qu'il contient le pattern recherché. Si zéro résultat → ne pas lire le fichier. Si match → appliquer la Règle B.

```powershell
Select-String -Path "<fullpath>" -Pattern "<pattern_cherché>"
```

#### B. Lecture par plage autour du TODO (fichier > 120 lignes)
Quand le numéro de ligne du TODO est connu (fourni par le scan initial), lire avec une fenêtre de ±60 lignes via `view_file` :
```
view_file(StartLine=max(1, todoLine-50), EndLine=todoLine+60)
```
Ne lire le fichier entier que si la signature globale ou la structure complète est indispensable pour comprendre le contexte.

#### C. Callers : utiliser `-Context` au lieu de `view_file` complet
Pour voir comment un composant est appelé, utiliser `-Context 3,12` sur `Select-String` plutôt que de lire le fichier appelant entièrement :
```powershell
Get-ChildItem -Recurse -Include "*.kt" "<root>" `
  | Select-String -Pattern "<NomDuComposant>" -Context 3,12 `
  | Format-List
```
Cela fournit 3 lignes avant + 12 lignes après chaque appel — suffisant pour voir les arguments passés — sans charger tout le fichier.

#### D. Pré-lecture exacte avant `edit_file` (CRLF & Caractères Arabes/Non-ASCII)
Sous Windows (retours à la ligne CRLF) et particulièrement pour les fichiers contenant des commentaires en arabe ou caractères spéciaux :
- **Ne jamais tenter de deviner** les espaces, tabulations ou fins de lignes d'un bloc multi-lignes.
- Toujours exécuter un `read_file` avec une fenêtre étroite (ex: `StartLine = todoLine - 5`, `EndLine = todoLine + 10`) juste avant d'appeler `edit_file`.
- Copier le texte cible **exactement tel que renvoyé** par `read_file` dans l'argument `Target`.
- Ne pas lancer de scripts PowerShell d'inspection de bytes (`GetBytes`, `IndexOf`) si `edit_file` échoue : faire simplement un `read_file` ciblé pour réaligner le `Target`.

### 1.3. Stratégie de Remplacement PowerShell (Fichiers Complexes/Longs)

Lorsque `edit_file` échoue sur une section longue ou multi-lignes contenant des caractères arabes, des marqueurs `//←`, ou des blocs imbriqués complexes, **utiliser la stratégie PowerShell par index de lignes** :

#### Règle d'Or — Toujours utiliser `[System.Collections.Generic.List[string]]::new()`
```powershell
# ✅ CORRECT — Utiliser List[string] et .Add() pour chaque ligne
$newLines = [System.Collections.Generic.List[string]]::new()
$newSection = [System.Collections.Generic.List[string]]::new()
$newSection.Add('    // ligne 1')
$newSection.Add('    // ligne 2')
# ...
foreach ($l in $newSection) { $newLines.Add($l) }

# ❌ INTERDIT — Ne jamais utiliser @(...) puis .AddRange() : provoque un crash de type
# $newSection = @('ligne1', 'ligne2')
# $newLines.AddRange($newSection)  ← CRASH : System.Object[] incompatible
```

#### Procédure de remplacement par index de ligne
```powershell
$filePath = "<chemin_fichier>"
$lines = [System.IO.File]::ReadAllLines($filePath, [System.Text.Encoding]::UTF8)
$newLines = [System.Collections.Generic.List[string]]::new()

for ($i = 0; $i -lt $lines.Count; $i++) {
    if ($i -eq <startIndex>) {
        # Injecter le nouveau contenu
        foreach ($l in $newSection) { $newLines.Add($l) }
        $i = <endIndex>  # sauter les anciennes lignes
    } else {
        $newLines.Add($lines[$i])
    }
}

[System.IO.File]::WriteAllLines($filePath, $newLines, [System.Text.Encoding]::UTF8)
Write-Host "Done. Lines: before=$($lines.Count) after=$($newLines.Count)"
```

#### ⚠️ Règle de Sécurité endIndex — Ne jamais avaler les accolades parentes

**RÈGLE OBLIGATOIRE** : Avant de fixer `$i = <endIndex>`, vérifier manuellement que la ligne `endIndex` (0-indexed) est bien la **dernière ligne appartenant au bloc remplacé**, et non une ligne du bloc parent environnant.

Méthode de vérification en 3 étapes :
1. Lire le bloc original avec `read_file(StartLine, EndLine)` sur une fenêtre couvrant les 5 lignes **après** la fin apparente du bloc cible.
2. Compter les paires `{` / `}` **à l'intérieur du bloc cible uniquement** pour identifier la ligne de fermeture exacte.
3. Vérifier que la ligne à `endIndex + 1` (0-indexed) est bien la première ligne extérieure au bloc (ex : un `}` appartenant au parent — `TextButton`, `Column`, `if`, etc.).

**Signal d'alerte** : si la ligne à `endIndex` est un `}` isolé, et que le bloc parent (ex : `TextButton { ... }`) n'a **pas** été inclus dans `newSection`, ce `}` appartient au parent → réduire `endIndex` de 1.

**Exemple d'erreur type (incident ObsTodayEditeur.kt) :**
```powershell
# ❌ FAUX : endIndex trop grand, avale le "}" du TextButton parent
if ($i -eq 114) {   # début bloc Row (0-indexed)
    foreach ($l in $newSection) { $newLines.Add($l) }
    $i = 126        # ligne 127 = "}" du TextButton → SKIPPÉ → Expecting '}'
}

# ✅ CORRECT : s'arrêter sur la "}" du Row, laisser le "}" du TextButton intact
if ($i -eq 114) {
    foreach ($l in $newSection) { $newLines.Add($l) }
    $i = 125        # ligne 126 = "}" du Row → limite exacte
}
```

#### Supprimer des lignes individuelles par condition
```powershell
# Pour supprimer des lignes spécifiques (TODO markers, //<-- lignes)
$lines = [System.IO.File]::ReadAllLines($filePath, [System.Text.Encoding]::UTF8)
$newLines = [System.Collections.Generic.List[string]]::new()
for ($i = 0; $i -lt $lines.Count; $i++) {
    if ($i -eq <indexDuTodo> -and $lines[$i] -match "//TODO\(...\)") { continue }
    if ($i -eq <indexDuMarqueur> -and $lines[$i] -match "//\s*<--") { continue }
    $newLines.Add($lines[$i])
}
[System.IO.File]::WriteAllLines($filePath, $newLines, [System.Text.Encoding]::UTF8)
```

#### Récupération après corruption de fichier (Git Restore)
Si un script PowerShell corrompt un fichier (lignes manquantes, contenu vide, etc.) :
```powershell
cd "<project_root>"
git checkout HEAD -- "<chemin_relatif_du_fichier>"
Write-Host "Restored"
```
Puis relire le fichier et vérifier le nombre de lignes avant de recommencer.

### 1.5. Present Beginner-Friendly Summary
**CRITICAL RULE**: Before explaining the details of the code changes, the assistant MUST present a beginner-friendly summary of the problem, the list of concerned files to change, and a brief explanation of what changes will be made. **CRITICAL EXECUTION MANDATE**: The assistant MUST invoke `replace_file_content` (or other write tools) to apply the code modifications and delete the TODO comments in the VERY SAME turn. NEVER end the turn after outputting the summary without calling the file editing tools.

### 2. Implement the fixes in Code / Delegate to Skills
- **Tag-Targeted Isolation (`t_a_`, `t_<tag>_`)**: When executed with a tag (such as `t_a_` or `t_b_`), apply fixes and clean up markers **only** for the tagged `//TODO(<tag>)` (and any associated `//<--`) and its chained relatives (`//TODO(... Relative Au Todo(<tag>): ...)`). Leave all other TODOs intact.
- **`v_u` Priority Override Check**: Immediately after scanning TODOs (and regardless of whether the TODO is relative, deferred, or standard), check if ANY scanned `TODO` line contains `v_u` or `v_u_`.
  - If a `TODO` containing `v_u` or `v_u_` is detected anywhere in the results, **stop fixing/resolving TODOs immediately** and redirect execution to launch the **`v_u`** skill instead. Do NOT resolve or delete any TODOs in this run.
- **Skill Dispatcher Check**: For each found `TODO` comment, check if it contains a trigger for another custom skill:
  - If it contains `/installer_globale_skill moi le skill <nom>` (e.g. `TODO: /installer_globale_skill moi le skill passe>recieve>val`) :
    1. Extraire `<nom>` depuis le commentaire (ex: `passe_recieve_val`).
    2. Vérifier si le skill existe déjà localement (`.agents/skills/<nom>/SKILL.md`) ou globalement.
    3. **S'il n'existe pas** : créer un SKILL.md minimal en inférant `name`, `description`, et `Trigger Phrases` à partir du nom et des commentaires adjacents du TODO.
    4. Exécuter les étapes de `installer_globale_skill` pour copier vers les deux répertoires globaux et supprimer la copie locale.
    5. Supprimer le TODO une fois l'installation confirmée.
  - If it contains `passe>recieve>val` or `passe_recieve_val` (e.g. `TODO: passe>recieve>val` or `TODO: passe>affiche_xxx`), execute the **Parameter Propagation (passe_recieve_val)** skill steps.
  - If it contains `log_` (e.g. `TODO: log_`), execute the **Real-Time Logcat Inspector (log_)** skill steps.
  - If it contains `sem_` (e.g. `TODO: sem_`), execute the **Semantics Inspector (sem_)** skill steps.
  - If it contains `con_` (e.g. `TODO: con_c` or `TODO: co_`), execute the **Concise Code (consize_comments)** skill steps.
  - If it contains `cop_` (e.g. `TODO: cop_`), execute the **Copy Package / Sibling Files (cop_last)** skill steps.
  - If it contains `room_d` (e.g. `TODO: room_d`), execute the **Room Database Query (room_d)** skill steps.
  - If it contains `t_git` or `search_last_todo_historique_git` (e.g. `TODO: t_git`), execute the **Search Last TODO Historique Git (search_last_todo_historique_git)** skill steps.
  - If it contains `tap screen` or `tap_screen` (e.g. `TODO: tap screen` or `fait tap screen`), execute the **Tap Android FAB (tap)** skill steps.
  - If it contains `<a_ici` or `<passe todo.relative` (without `on_`), execute the **Passe Paramètre Ici (passe_paramater_a_ici)** skill steps.
  - If it contains `<passe_on todo.relative` or `on_a_ici_` or `<a_ici on_`, execute the **Passe on_ Callback Ici (passe_on_au_ici)** skill steps.
  - If it contains `supp_val_` or `remplace_par_param_` or `val_to_param` (e.g. `TODO: supp_val_` or `TODO: supp_val_ affiche_X`), execute the **Supprimer Val → Param (supp_val_et_remplace_par_passed_paramater_depuit_parent_val)** skill steps.
- **Standard Fixes & Mandatory Implementation**: If no skill trigger is matched, analyze the `TODO` comment requirements, **fully implement the required feature, fix, or business logic code in the file(s)** specified or implied by the `TODO`, verify that the code solution satisfies the `TODO` requirement, and ONLY THEN delete the `TODO` comment and its indicator lines (such as `//<--`, `//<-`, or inline TODO pointers) using `replace_file_content` or `multi_replace_file_content`. Never delete a `TODO` comment without first implementing the code functionality it demands.
- **CRITICAL RULE**: Do NOT run compilation (like gradle compile) to verify errors during the `t_` skill execution. The `t_` skill is strictly to apply the code fixes without compiling. Compilation should only be run if explicitly requested by the user.


### 3. Report Success and Display Changed Files
Provide the user with a simple report at the end.
**CRITICAL RULE**: Do NOT display any details, explanations, code blocks, or summaries of the changes made to the code in the final report.
The final report must only include:
- **The time to complete the quest (e.g., "Temps estimé pour terminer la quête : 1:30").**
- **The list of changed files with clickable links.**
