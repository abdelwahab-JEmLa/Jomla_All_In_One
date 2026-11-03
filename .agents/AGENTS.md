# Project Rules for ClientJetPack

## Koin Module Lifecycle & Compose Navigation
- The project dynamically loads/unloads heavy Koin modules (`heavyModules`) to conserve memory.
- To prevent `NoBeanDefFoundException` crashes during screen composition and navigation transitions:
  - **Load Before Use**: Always ensure `GlobalContext.get().loadModules(heavyModules)` is called before navigating to or rendering screens that depend on these modules.
  - **Observe Readiness State**: Never compose the destination screen directly if it injects dynamic dependencies. Instead, observe the readiness state (e.g., `heavyReady` Flow/State) and render a loading placeholder until it is `true`.
  - **Avoid Premature Unloading**: Do not unload modules prematurely while transitions or animations to/from the screen are still active, as recomposition may still request the dependencies.
  - **Scoping Dynamic Injections**: In routing components or parent screens (e.g. `MainActivity` or layout hosts containing multiple AppTypes), never invoke `koinInject()` at the root level for dynamic or conditionally loaded dependencies. Defer their injection directly into the conditional branches or child composables that are only rendered when the module is loaded.

## Room Database Versioning
- Whenever an entity model is updated (such as adding or modifying properties/fields in schemas like `M3CouleurProduitInfos`), always:
  - Increment the database version in `AppDatabase.kt`.
  - Document the exact changes in the version comment (e.g., `// Bumped from X → Y: added <field_name> to <entity_name>`).

## Kotlin Performance Best Practices
- **Enum Entries**: Prefer using `Enum.entries` instead of `Enum.values()` when iterating or filtering enums in Kotlin to avoid unnecessary array allocations on each invocation.

## Project References Resolution
- Le mot-clé/déclencheur `ref_json` ou `references` correspond à la configuration globale des chemins de projet dans [references.json](file:///C:/Users/Abou%20Mohamed/.gemini/antigravity-cli/references.json).
- Utilisez toujours les chemins définis dans ce fichier pour cibler les opérations sur d'autres applications.
- **Accès au fichier protégé** : Étant donné que `references.json` se trouve dans un répertoire protégé par le système bloquant l'outil `view_file`, utilisez **exclusivement** PowerShell (`Get-Content -Path "C:\Users\Abou Mohamed\.gemini\antigravity-cli\references.json"`) via `run_command` pour lire son contenu.

## Résolution des Noms de Skills Globaux
- Toute référence à `h_` (ou `help_skill`/`help_skills`), `b_c` (ou `build_client`), `p_v` ou `lit_patterns` (ou `read_c_p`/`c_p`) désigne respectivement les répertoires de skills globaux sous `~/.gemini/config/skills/` (ex: `Puch_Skills/build_client`, `Puch_Skills/p_v`, `h_`, `lit_patterns`).

## Thermal Print Customizations (Print Without Products)
- When printing receipts or tickets, the Bluetooth printing module supports printing a summary receipt without listing individual products (useful for credit payments or quick totals).
- Pass `printWithoutProducts = true` to `printBluetoothReceipt` or `printBluetoothOnly` to omit detailed product lines while keeping the totals, count of items, client name, and credit details intact.


## Conventions de Compilation & Déploiement (`build_client`)
- Pour compiler la version cliente, utilisez le skill global `build_client` (`b_c`, `bc_` ou `b_c_all`).
- **Compilation sans incrément (famille `b_cv`)** : Si le déclencheur est de type `b_cv` (ex: `b_cv_vendeur`, `b_cv_presenter`, `b_cv_all` ou `b_cv`), conservez la version propre actuelle lue dans `build.gradle.kts`. **N'exécutez pas** l'étape Git `p_v` à la fin du déploiement car la version n'est pas modifiée.
- **Comportement Ciblé** : Si l'utilisateur cite spécifiquement l'une des applications (ex: `b_c_all`/`AllInOne`, `b_c_host`/`VendeurHost`, `b_c_presenter`/`PresenterScreen`), ne compiler que l'application demandée. Si aucune n'est citée explicitement, compiler séquentiellement les 3 applications.
- **Format de version propre** : L'incrémentation de version dans [build.gradle.kts](file:///D:/AndroidStudioProjects/ClientJetPack/app/build.gradle.kts) doit incrémenter le troisième chiffre de la version propre (ex: `1.14.0` devient `1.14.1`) dans le format `1.14.1$appSuffix`, sans numéro de build additionnel (.17) ni timestamp (_24.20:22).
- **Déploiement avec/sans ZIP** :
  - **Sans ZIP (ex: `b+1`)** : Déployez directement les dossiers extraits (`0.`) sur le téléphone via ADB, sans créer de fichier ZIP.
  - **Avec ZIP (ex: `b+1+z`)** : Compressez l'export sous le nom `Client_V_<VERSION>.zip` (où `<VERSION>` est la version propre, ex: `1.14.4`) et poussez le ZIP ainsi que les dossiers extraits sur le téléphone.
- **Export & Déploiement `9_Client_App_Last`** :
  - Lors de l'export local et du déploiement ADB, copiez et poussez systématiquement les APKs dans le dossier commun `Playe_Store/9_Client_App_Last/` sous les noms renommés :
    - `AllInOne` (`a_AllInOne.apk`) ➔ `1 Centrale App.apk`
    - `VendeurHost` (`b_JomLaElectroLivreurGrossist_VendeurHost.apk`) ➔ `2 Vendeur App.apk`
    - `PresenterScreen` (`c_JomLaElectroLivreurGrossist_PresenterScreen.apk`) ➔ `3 Ecran Client Boutique.apk`
- **Restauration de configuration** : Assurez-vous de restaurer immédiatement [M00CentralParametresOfAllApps.kt](file:///D:/AndroidStudioProjects/ClientJetPack/app/src/main/java/EntreApps/Shared/Models/M00CentralParametresOfAllApps.kt) après le build pour garder Git propre.
- **Résolution de ADB** : Si la commande `adb` n'est pas reconnue globalement, utilisez le chemin absolu de l'exécutable sous `$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe` pour effectuer les opérations de push.
- **PowerShell Argument Quoting** : Lorsque vous passez des arguments contenant des préfixes de points (ex: `-PappSuffix=.a_AllInOne`) dans PowerShell, enveloppez toujours l'argument entier de double guillemets (ex: `"-PappSuffix=.a_AllInOne"`) pour éviter que PowerShell n'interprète mal la chaîne de caractères.
- **Enchaînement Git** : À la fin du processus de compilation et déploiement de `build_client` (`b_c`), lancez automatiquement le skill global `p_v` pour commiter la version, créer/écraser le tag de version spécifique (ex : `v1.14.0.12`) en y incluant la description des changements depuis la version précédente (`version - 1`), mettre à jour le tag `par_version_instaled` et tout pousser vers les dépôts distants (`github` et `origin`).
- **Déploiement Post-Build** : Si un build ou un déploiement a besoin d'être poussé manuellement après coup sur le téléphone, ne relancez pas la compilation. Utilisez la commande ADB push appropriée (avec ou sans ZIP selon la demande) sur le dossier d'export existant.
- **Vérification ADB non-bloquante** : Comme pour l'application Tahfid, la vérification de la connexion du téléphone via ADB doit se faire au moment du déploiement (étape 4). Si le téléphone n'est pas détecté, l'assistant doit demander à l'utilisateur s'il est branché. En cas d'absence, le script doit proposer de conserver uniquement l'export local sur le bureau (sans bloquer ni annuler la compilation).
- **Exécution par Script dédié (`scratch/`)** : Pour les builds multi-cibles séquentiels (ex: `b+1`, `b_c`), privilégiez l'exécution via un script Python ou PowerShell dédié dans `scratch/` qui enchaîne les configurations de paramètres, l'appel Gradle `-PappSuffix`, la copie des APKs et garantit dans un bloc `finally` la restauration systématique de `M00CentralParametresOfAllApps.kt`.
- **Invalidation de Cache & Validation DEX lors des Builds Multi-Cibles** :
  - Ne jamais utiliser le drapeau `--build-cache` lors des builds séquentiels avec permutation des paramètres dans `M00CentralParametresOfAllApps.kt` (ex: `b+1`, `b_c`). Le compilateur incrémental Kotlin réutilise sinon le cache DEX de la variante précédente, produisant des APKs identiques.
  - Avant de lancer le build de chaque variante, supprimer les classes intermédiaires `app/build/tmp/kotlin-classes/debug/EntreApps/Shared/Models/M00CentralParametresOfAllApps*.class` et le répertoire de cache dex `app/build/intermediates/dex/debug/`.
  - Effectuer une mise à jour de l'horodatage (`os.utime`) + attente 1 seconde sur `M00CentralParametresOfAllApps.kt` après écriture pour que le daemon Gradle détecte formellement la modification.
  - **Validation binaire obligatoire** : Avant toute copie ou déploiement ADB, vérifier par inspection des fichiers `classes*.dex` de l'APK généré (via Python `zipfile`) que :
    - **PresenterScreen** : `classes9.dex` contient `-OTmoNn0cljrRuhVR2sp` (Telephone_de_presentation) ET `JomLaElectroLivreurGrossist_PresenterScreen`.
    - **VendeurHost** : `classes9.dex` contient `-OV9dYujH9cA3yEx8AY2` (AbdelwahabTravailleChezGros_KeyId) ET `JomLaElectroLivreurGrossist_VendeurHost`.
    - **AllInOne** : `classes9.dex` ou `classes10.dex` contient `-OV9dYujH9cA3yEx8AY2` ET `AllInOne`.
  - Si la vérification échoue, arrêter immédiatement le build et signaler l'anomalie sans copier l'APK.


## Color Media Presentations & GIF Conversion
- **Adding Colors**: Adding a new color/variant should be a simple text-only creation operation (Type.Nom), without launching a file picker immediately.
- **Media Picking & Cleanup**: In edit panels, provide separate options for image (🖼) and video (🎥) gallery pickers. When a new file is picked, delete/erase any existing files under the previous media extension to prevent stale files, update `extensionDisponible`, and update `il_a_une_video_presentaion` accordingly.
- **GIF Conversion & Playback**: Instead of playing heavy raw video files using video players (like ExoPlayer) in presentation screens, convert the picked videos to GIFs (or render them as GIF) to display them using lightweight GIF loaders (e.g., Glide or looping animations). This limits memory footprint and avoids native media player crashes.

## Fast File Deployment (zip_colle / z_ / z_c)
- **History Mapping Lookup**: When the user triggers the file copy skill (`z_`, `z_c`, or `zip_colle`), always prioritize using the local mapping file `.zip_colle_history.json` at the root of the workspace. If the filename exists as a key, use its absolute path immediately.
- **Search Optimization**: If the file path is not found in the history mapping, restrict any recursive file searches strictly to the `app/src/` subdirectory of the workspace to avoid scanning heavy generated folders (like `.gradle`, `.git`, or `build`), which reduces search times from 20s to <0.2s.
- **History Update**: Upon successfully copying or updating a file, update or create the `.zip_colle_history.json` file in the workspace root with the new mapping `{"FileName.kt": "Absolute/Path/To/FileName.kt"}`.

## Customizations & /learn Workflow
- **Mandatory Proposal**: Whenever a `/learn` command is run or rules/skills modifications are proposed, always create a `learning_proposal.md` artifact detailing the changes.
- **Explicit Consent**: Never write, overwrite, or edit any configuration files (such as project rules, global rules, or skill Markdown files) without displaying the proposal first and obtaining the user's explicit approval to proceed.

## In-Memory State and Room Upsert Operations
- **Room Dao Upsertions**: When persisting models (e.g. `M3CouleurProduitInfos` or `M10OperationVentCouleur`) that can either be new creations or updates, always call `@Upsert` (or `upsert()`) in the Dao interface instead of `@Update` (or `update()`). Using `update()` on non-existent primary keys silently drops the save operation.
- **ViewModel List Synchronization**: When updating Compose state lists (e.g., `list_M03CouleurProduitInfos` or `list_M10OperationVentCouleur`), ensure the update logic handles both cases:
  1. Map over the list to update/replace existing matching elements (by `keyID`).
  2. Append new items to the list if they are not already present.
  Example pattern:
  ```kotlin
  val current = vm.active_Datas.list_X ?: emptyList()
  val updatedMap = payload.associateBy { it.keyID }
  val updatedExisting = current.map { existing -> updatedMap[existing.keyID] ?: existing }
  val newOnly = payload.filter { it.keyID !in current.map { it.keyID }.toSet() }
  vm.active_Datas.list_X = updatedExisting + newOnly
  ```

- **Search Query Clearing after Item Creation**: When implementing inline creation actions directly inside a search component (like the "Add" button icon inside an `OutlinedTextField` or search bar), always ensure that the search input query is reset/cleared (e.g. calling `onSearchTextChange("")` or the corresponding active values setter like `update_activeCentralValuesfastSearchProduitPourVent("")`) immediately upon successful insertion.

## Skill Triggers in TODOs
- Si le déclencheur d'un skill (ex: `t_copie_compos_et_fit`, `zip_colle`, etc.) est présent dans un commentaire `TODO`, l'agent doit automatiquement lancer ce skill.
- **Priorité absolue de `v_u`** : Dès le scan initial d'un skill `t_`, si N'IMPORTE QUEL `TODO` trouvé contient le motif `v_u` (ou `v_u_`) — qu'il s'agisse d'un TODO standard, relatif ou différé —, l'agent **ne doit résoudre ou supprimer AUCUN TODO** et doit immédiatement basculer vers l'exécution directe du skill `v_u` (copie des fichiers modifiés non commités dans le presse-papiers et `hist_copie.md`).
- L'agent doit également lire les instructions du skill `t_` (qui gère les TODOs) pour adopter le même comportement de résolution, et analyser/apprendre du contexte fourni pour exécuter la tâche.

## Jetpack Compose Navigation Parameter Binding
- When passing variables that change dynamically (such as visibility flags, active settings, or filters) to screens hosted inside a `NavHost` destination block:
  - **Avoid Raw Primitives**: Do not pass raw primitives (like `Boolean`, `String`, `Int`) directly as parameters of the parent NavHost function. The NavHost's content builder caches destination lambdas, preventing parameter updates from triggering recomposition.
  - **Use Shared State**: Prefer retrieving these values from a shared state container (like `FocusedValuesGetter.active_Central_Values` or shared ViewModels) directly inside the destination screen.
  - **Use Lambda Getters**: If parameters must be passed, wrap them in lambda getters (e.g., `affiche_buttons: () -> Boolean`) to ensure Compose registers the read dependency within the active screen composition.

## App Architecture Routing (App2 vs App4)
- **App2 (`MainLazyList_App2.kt`)** est **toujours** le `PresenterScreen` (`AppType.JomLaElectroLivreurGrossist_PresenterScreen`). Il ne nécessite jamais de tri cartons-en-premier : toujours passer `prioritize_cartons = false` dans tout appel à `ProductListFilterLogic.compute()` depuis ce fichier.
- **App4 (`b_List_LazyColumnList_App4.kt`)** est utilisé pour VendeurHost et AllInOne. La détection du compte actif se fait via `M00CentralParametresOfAllApps.get_Default().au_Lence_Set_Compt_Ac_KeyId == Compts.Telephone_de_presentation.keyId`.

## ProductListFilterLogic — Comportement du `classement`
- Le paramètre `classement` (map `keyID → index`) dans `groupAndSort()` représente l'ordre de la **session en cours**. Il doit être ignoré sur le PresenterScreen pour éviter qu'un classement résiduel de session antérieure ne perturbe l'ordre par groupes de catégories.
- Quand `prioritize_cartons = false`, le tri final est : **catalogue.position → catégorie.positionDouble uniquement**, sans `.thenBy { classement[...] }`.

## Windows PowerShell Clipboard File Drop Compatibility
- Under Windows PowerShell 5.1, `Set-Clipboard -Path` is not supported and throws a parameter matching error.
- Always use the .NET `[System.Windows.Forms.Clipboard]::SetFileDropList($fileCollection)` method with `Add-Type -AssemblyName System.Windows.Forms` when placing file paths onto the Windows clipboard.
- When calling PowerShell inline commands via `run_command` (e.g. `pwsh -Command "..."`), always escape `$` signs in variable names (e.g. `\$fileCollection`) or execute dedicated python/powershell script files (like `fast_cc.py`) to prevent shell variable substitution syntax errors.

## Copy Skills & Uncommitted Files Exclusion (`cu_` / `copy_uncomited`)
- When collecting, bundling, or copying uncommitted or modified files (e.g., via `cu_`, `copy_uncomited`, `sc_u`, or git status filters):
  - Always explicitly exclude auto-generated copy tracking and history files (`hist_copie.md`, `list_copied_files`).
  - History files should only be used as recording destinations, never as source payload files to copy to the clipboard.

## Reliable Multi-Line PowerShell Execution
- When executing complex multi-line PowerShell scripts (e.g. scripts with `foreach`, nested string formatting, or multiple variable assignments), avoid passing them inline via `pwsh -Command "..."`.
- Instead, write the script to a `.ps1` file inside the `scratch/` directory and execute it via `pwsh -ExecutionPolicy Bypass -File "<scratch_path>\script.ps1"`.

## Jetpack Compose Icon Safety & Imports
- When adding or modifying icons in Jetpack Compose, **only use core default icons** (e.g., `Icons.Default.Info`, `Icons.Default.Share`, `Icons.Default.Star`, `Icons.Default.Warning`, `Icons.Default.Menu`, `Icons.Default.PlayArrow`, `Icons.Default.Check`, `Icons.Default.CheckCircle`).
- **DO NOT use extended icons** (like `Icons.Default.Send`, `Icons.Default.Email`, etc.) unless you are 100% sure the `androidx.compose.material:material-icons-extended` dependency is integrated.
- **Explicit Imports Mandatory**: When adding any icon reference (e.g. `Icons.Default.Warning`), always verify and add the corresponding explicit import (e.g. `import androidx.compose.material.icons.filled.Warning`) to the file's imports section, as Compose files in this project use explicit non-wildcard imports.



