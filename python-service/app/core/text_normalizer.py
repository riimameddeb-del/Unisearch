import re

from nltk.stem import PorterStemmer
from unidecode import unidecode

from app.utils.stop_words import ENGLISH_STOP_WORDS

stemmer = PorterStemmer()


def normalize_text(text: str) -> str:
    # 1. Minuscules et suppression des accents
    text = unidecode(text).lower()

    # 2. Supprimer la ponctuation et les chiffres
    text = re.sub(r"[^a-z\s]", " ", text)

    # 3. Tokenisation
    words = text.split()

    # 4. Supprimer les mots vides, les lettres isolées et les chaînes trop longues
    filtered_words = [
        word for word in words
        if word not in ENGLISH_STOP_WORDS and 1 < len(word) <= 100
    ]

    # 5. Stemming (algorithme de Porter)
    return " ".join(stemmer.stem(word) for word in filtered_words)