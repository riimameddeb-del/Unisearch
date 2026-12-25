import base64
import getpass
import json
import urllib.parse
import urllib.request

URL = "http://localhost:8080/api/search/inverted-index?query="

# À REMPLIR : requête -> ids des documents que TU juges pertinents
JUDGMENTS = {
    "atomic model electrons": {4},
    "desert skyscrapers": {5},
    "Roman religion in Pompeii": {6},
    "sprint product backlog": {10},
    "city life": {5, 6},
    "planning": {5, 10},
}

user = input("Utilisateur : ")
password = input("Mot de passe (visible) : ")
token = base64.b64encode(f"{user}:{password}".encode()).decode()

totals = [0.0, 0.0, 0.0, 0.0]

for query, relevant in JUDGMENTS.items():
    request = urllib.request.Request(
        URL + urllib.parse.quote(query),
        headers={"Authorization": f"Basic {token}"},
        )
    with urllib.request.urlopen(request) as response:
        retrieved = [doc["id"] for doc in json.load(response)]

    found = len(relevant.intersection(retrieved))
    precision = found / len(retrieved) if retrieved else 0.0
    recall = found / len(relevant) if relevant else 0.0
    f1 = (2 * precision * recall / (precision + recall)
          if precision + recall else 0.0)
    p3 = len(relevant.intersection(retrieved[:3])) / 3

    for i, value in enumerate((precision, recall, f1, p3)):
        totals[i] += value

    print(f"{query!r} -> {retrieved}")
    print(f"  P={precision:.2f}  R={recall:.2f}  F={f1:.2f}  P@3={p3:.2f}")

p, r, f, p3 = (total / len(JUDGMENTS) for total in totals)
print(f"\nMOYENNE  P={p:.2f}  R={r:.2f}  F={f:.2f}  P@3={p3:.2f}")