---
name: cont_copie
description: >-
  Use this skill when the user types "cont_copie" or "cont_copie_".
  Creates a structured artifact resume_contexte.md summarizing the current
  conversation session (completed TODOs, pending tasks, modified files,
  next steps, key constraints), then copies the full artifact content
  to the Windows clipboard automatically.
---

# Skill: cont_copie — Résumé Contexte + Copie Presse-Papiers

## Déclencheur
`cont_copie` ou `cont_copie_`

---

## Étapes à Exécuter

### 1. Analyser le contexte de la session
Lire le contexte disponible (résumé de conversation, fichiers modifiés, TODOs) et identifier :
- ✅ Ce qui a été **complété** (TODOs résolus, fichiers modifiés)
- ❌ Ce qui est **en attente** (TODOs restants, prochaine étape)
- 📁 **Fichiers clés** modifiés (non commités si possible via `git status`)
- 📌 **Contraintes** importantes à ne pas oublier

### 2. Créer l'artifact `resume_contexte.md`
Écrire dans l'artifact directory de la conversation courante :
`<artifact_dir>/resume_contexte.md`

Le fichier doit suivre ce template :

```markdown
# 📋 Résumé du Contexte — Session <NomProjet>

> Généré le : <DATE> | Projet : `<WORKSPACE_PATH>`

---

## 🎯 Objectif Principal
<Description courte de la tâche globale>

---

## ✅ Complété
<Liste des TODOs/tâches terminés avec fichier lié>

---

## ❌ En Attente — Prioritaire
<Liste des tâches restantes avec détails>

---

## 🏗️ Comment <fonctionnalité> est créée
<Flux ASCII ou description si pertinent>

---

## 📤 Comment <envoi/intégration> fonctionne
<Flux ASCII ou description si pertinent>

---

## 📁 Fichiers Clés

| Fichier | Statut |
|---|---|
| `fichier.kt` | ✅ Modifié / ❌ À créer / 🔄 En cours |

---

## 📌 Contraintes à Respecter
- <contrainte 1>
- <contrainte 2>

---

## ⏭️ Prochaine Étape
\`\`\`
1. ...
2. ...
\`\`\`
```

> **Important** : Adapte les sections au contexte réel. Supprime les sections non pertinentes. Ajoute des sections spécifiques si nécessaire (ex: design schéma, API, etc.).

### 3. Copier le contenu dans le presse-papiers

Écrire le script suivant dans `<artifact_dir>/scratch/copy_to_clipboard.ps1` puis l'exécuter :

```powershell
Add-Type -AssemblyName System.Windows.Forms

$filePath = "<artifact_dir>/resume_contexte.md"
$content = Get-Content -Path $filePath -Raw -Encoding UTF8

[System.Windows.Forms.Clipboard]::SetText($content)

Write-Host "✅ Contenu copié dans le presse-papiers !"
```

Exécuter via :
```powershell
pwsh -ExecutionPolicy Bypass -File "<artifact_dir>/scratch/copy_to_clipboard.ps1"
```

### 4. Confirmer à l'utilisateur
Répondre avec :
- ✅ Artifact créé : lien cliquable vers `resume_contexte.md`
- ✅ Contenu copié dans le presse-papiers
- Points clés en attente (1-2 lignes max)

---

## Règles
- Ne jamais demander de confirmation avant d'exécuter — agir directement.
- Toujours remplacer (`Overwrite: true`) si `resume_contexte.md` existe déjà.
- Utiliser `[System.Windows.Forms.Clipboard]::SetText()` (jamais `Set-Clipboard -Path`).
- Réponse finale concise : pas de re-résumé du contenu de l'artifact.
