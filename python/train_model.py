# train_model.py

from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.linear_model import LogisticRegression
from sklearn.pipeline import Pipeline
from sklearn.model_selection import train_test_split
import joblib

# Sample training data (you should replace this with real labeled claim data)
descriptions = [
    "Car accident, minor damage",
    "Fire damage to house",
    "Car was stolen",
    "Lost luggage during flight",
    "Fraudulent claim for old damage",
    "Water pipe burst",
]
amounts = [5000, 200000, 150000, 12000, 10000, 25000]
labels = [0, 1, 1, 0, 1, 0]  # 1 = Fraud, 0 = Not Fraud

# Combine description vector + amount as feature input
vectorizer = TfidfVectorizer()
X_desc = vectorizer.fit_transform(descriptions)
import numpy as np
X = np.hstack([X_desc.toarray(), np.array(amounts).reshape(-1, 1)])
y = labels

# Train model
model = LogisticRegression()
model.fit(X, y)

# Save both model and vectorizer
joblib.dump(vectorizer, "vectorizer.pkl")
joblib.dump(model, "fraud_model.pkl")

print("✅ Model and vectorizer saved!")
