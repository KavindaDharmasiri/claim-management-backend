# train_model.py
import pandas as pd
from sklearn.linear_model import LogisticRegression
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.pipeline import Pipeline
import joblib

# Sample data
data = {
    "description": [
        "stolen car", "accidental fire", "lost phone",
        "minor scratch", "regular maintenance", "fraudulent claim"
    ],
    "claimAmount": [150000, 200000, 50000, 3000, 2000, 300000],
    "label": [1, 1, 1, 0, 0, 1]  # 1 = fraud, 0 = normal
}

df = pd.DataFrame(data)

# Pipeline: vectorize description + add amount
vectorizer = TfidfVectorizer()
X_text = vectorizer.fit_transform(df["description"])
X_full = pd.DataFrame(X_text.toarray())
X_full["amount"] = df["claimAmount"]

model = LogisticRegression()
model.fit(X_full, df["label"])

# Save model & vectorizer
joblib.dump(vectorizer, "vectorizer.pkl")
joblib.dump(model, "fraud_model.pkl")
