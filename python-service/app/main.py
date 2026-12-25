
from fastapi import FastAPI

from app.api.routes.preprocessing_routes import router as preprocessing_router

app = FastAPI(
    title="UniSearch NLP API",
    description="Service de prétraitement linguistique pour la plateforme UniSearch",
    version="1.0.0"
)

app.include_router(
    preprocessing_router,
    prefix="/api",
    tags=["Preprocessing"]
)


@app.get("/")
def home():
    return {
        "message": "UniSearch NLP API is running"
    }
