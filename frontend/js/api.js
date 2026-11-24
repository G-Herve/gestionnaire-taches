const API_URL = "http://localhost:8080/api";

async function listerTaches() {
    const reponse = await fetch(`${API_URL}/taches`);
    if (!reponse.ok) {
        throw new Error("Erreur " + reponse.status);
    }
    return await reponse.json();
}

async function creerTache(titre, description, utilisateurId) {
  const reponse = await fetch(`${API_URL}/taches`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ titre, description, utilisateurId })
  });
  if (!reponse.ok) {
    throw new Error("Erreur " + reponse.status);
  }
  return await reponse.json();
}

async function changerStatut(id, statut) {
  const reponse = await fetch(`${API_URL}/taches/${id}/statut`, {
    method: "PATCH",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ statut })
  });
  if (!reponse.ok) {
    throw new Error("Erreur " + reponse.status);
  }
  return await reponse.json();
}

async function supprimerTache(id) {
  const reponse = await fetch(`${API_URL}/taches/${id}`, { method: "DELETE" });
  if (!reponse.ok) {
    throw new Error("Erreur " + reponse.status);
  }
}