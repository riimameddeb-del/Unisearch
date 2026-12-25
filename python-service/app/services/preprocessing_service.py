
from app.core.text_normalizer import normalize_text


def preprocess_text(text: str) -> dict:
    # Normaliser le texte
    processed_text = normalize_text(text)

    # Diviser le texte en tokens
    tokens = processed_text.split()

    return {
        "original_text": text,
        "processed_text": processed_text,
        "tokens": tokens
    }
