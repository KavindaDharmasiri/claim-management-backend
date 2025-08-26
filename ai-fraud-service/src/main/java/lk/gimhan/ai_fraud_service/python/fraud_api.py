# fraud_api.py
from fastapi import FastAPI
from pydantic import BaseModel
import joblib
import numpy as np

app = FastAPI()

vectorizer = joblib.load("vectorizer.pkl")
model = joblib.load("fraud_model.pkl")

class FraudRequest(BaseModel):
    description: str
    claimAmount: float

@app.post("/fraud-check")
def check_fraud(req: FraudRequest):
    desc_vector = vectorizer.transform([req.description])
    features = np.hstack([desc_vector.toarray(), [[req.claimAmount]]])
    fraud_prob = model.predict_proba(features)[0][1]  # Probability of class=1
    return { "fraudProbability": round(fraud_prob, 2) }
