# UniSearch

**University Information Retrieval System**

Projet universitaire réalisé **en équipe de 4** (Licence Informatique et Multimédia, SESAME, module *Techniques d'indexation et de référencement*).
Dépôt d'origine de l'équipe : [hanabougacha315-afk/Unisearch](https://github.com/hanabougacha315-afk/Unisearch)

UniSearch est une application Web de recherche documentaire universitaire permettant de retrouver des documents PDF en anglais (cours, TD, TP, examens) à partir de mots-clés.

## Objectif du projet

Développer un mini-système de recherche d'information reposant sur les techniques suivantes :

- Analyse lexicale et tokenisation
- Élimination des stop words
- Normalisation et stemming de Porter
- Indexation automatique
- Fichier inversé
- Pondération TF-IDF
- Similarité cosinus

## Démonstration

GLISSER_LA_VIDEO_ICI

La vidéo montre la connexion, la recherche « scrum master » avec les scores, l'ajout et l'indexation d'un PDF, puis l'administration (réindexer, supprimer) et la création d'un compte.

## Comment fonctionne la recherche

1. **Ajout d'un PDF** : le texte est extrait avec Apache PDFBox.
2. **Prétraitement** (service Python) : minuscules, suppression des accents, de la ponctuation et des chiffres, découpage en mots, suppression des mots vides anglais, puis stemming de Porter (`indexing` et `indexed` deviennent `index`).
3. **Index inversé** (MySQL) : pour chaque terme, la liste des documents qui le contiennent et sa fréquence (tables `terms` et `postings`).
4. **Recherche** : la requête subit le même prétraitement, chaque terme est pondéré par **TF × IDF** (IDF lissé : `ln((N + 1) / (DF + 1)) + 1`), et les documents sont classés par **similarité cosinus** avec la requête.

## Rôles

| Rôle | Accès |
|---|---|
| Étudiant | Recherche et téléchargement des documents |
| Enseignant | + ajout de PDF et statistiques d'indexation |
| Administrateur | + réindexation et suppression des documents |

## Technologies utilisées

- Java 21, Spring Boot, Spring Security, Spring Data JPA
- Thymeleaf, HTML, CSS
- MySQL
- Apache PDFBox
- Python, FastAPI, NLTK

## Fonctionnalités principales

- Inscription et connexion (étudiant, enseignant, administrateur)
- Recherche de documents et classement par pertinence
- Téléchargement des documents
- Ajout de PDF avec extraction et indexation automatiques
- Statistiques d'indexation
- Réindexation et suppression des documents par l'administrateur

## Organisation du projet

```text
Unisearch/
├── unisearch_backend/    # Application Spring Boot
├── python-service/       # Prétraitement du texte (FastAPI)
└── README.md
```

## Lancement

1. Démarrer MySQL et vérifier la configuration dans `application.properties`.
2. Définir la variable d'environnement `DB_PASSWORD`.
3. Démarrer le service Python :
   ```
   cd python-service
   python -m venv .venv
   .venv\Scripts\activate
   pip install -r requirements.txt
   uvicorn app.main:app --port 8000
   ```
4. Lancer `UnisearchBackendApplication` depuis IntelliJ.
5. Ouvrir http://localhost:8080

## Équipe

Projet réalisé par **Hana Bougacha**, **Intissar Rezgui**, **Rima Meddeb** et **Yassmine Kachroud** (groupe LIM3A).

## Licence

Projet universitaire.
