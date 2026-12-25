
from pydantic import BaseModel, Field

class TextRequest(BaseModel):
    text: str = Field(..., min_length=1)


class TextResponse(BaseModel):
    original_text: str
    processed_text: str
    tokens: list[str]
