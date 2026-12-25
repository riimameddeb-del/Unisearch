# UniSearch

**University Information Retrieval System**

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

## Licence

Projet universitaire.
