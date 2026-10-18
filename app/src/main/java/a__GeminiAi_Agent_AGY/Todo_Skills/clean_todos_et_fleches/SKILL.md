---
name: clean_todos_et_fleches
description: Supprime tous les commentaires TODO et les flèches/pointeurs d'indication (//<--) de l'ensemble du projet sans altérer le code.
---

# Skill - Nettoyage des TODOs et des Flèches (clean_todos_et_fleches)

Ce skill permet d'analyser l'ensemble des fichiers Kotlin du projet et d'en retirer automatiquement tous les commentaires de TODOs ainsi que les flèches de pointage (`//<--`) laissées lors du développement ou des requêtes d'aide, tout en préservant scrupuleusement le code fonctionnel.

---

## Trigger Phrases
- `ct_`
- `clean_todos`
- `efface_todos`
- `del_todos`
- `clean_fleches`
- `efface_todos_et_fleches`

---

## Règles et Étapes d'Exécution

### 1. Périmètre de recherche
- Scanner récursivement les fichiers `.kt` dans `app/src/main/java`.
- **Exclure impérativement** :
  - Le répertoire de skills/documentation : `app/src/main/java/a__GeminiAi_Agent_AGY/`
  - Les répertoires générés (`build/`, `.gradle/`, `.git/`, etc.)
  - Les fichiers de configuration Markdown (`.md`)

### 2. Détection des cibles
Rechercher les lignes contenant :
- **TODOs** :
  - `//\s*TODO.*`
  - `//\s*TODO\([0-9.a-zA-Z]+\):?.*`
  - Blocs multi-lignes de TODO si présents
- **Flèches et pointeurs** :
  - `//\s*<--.*` (ex: `//<--`, `// <--`, `// <---`, `// <-- ...`)

### 3. Nettoyage intelligent
- **Cas 1 : Ligne contenant uniquement le commentaire**
  - Si la ligne ne contient rien d'autre que du whitespace et le commentaire (`// TODO...` ou `//<--...`), supprimer la ligne entière (ou la laisser vide si nécessaire pour préserver l'espacement logique).
- **Cas 2 : Ligne contenant du code suivi de la flèche ou du TODO**
  - Exemple : `OutlinedTextField(      //<--`
  - Remplacer par : `OutlinedTextField(` en conservant le code intact et en retirant les trailing whitespaces superflus.

### 4. Vérification
- S'assurer qu'aucune parenthèse, virgule ou accolade n'a été altérée.
- Faire un récapitulatif clair du nombre de TODOs et de flèches supprimés ainsi que de la liste des fichiers nettoyés.
