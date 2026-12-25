
from fastapi import APIRouter

from app.schemas.text_schema import TextRequest, TextResponse
from app.services.preprocessing_service import preprocess_text

router = APIRouter()


@router.post("/preprocess", response_model=TextResponse)
def preprocess(request: TextRequest):
    result = preprocess_text(request.text)

    return TextResponse(**result)
