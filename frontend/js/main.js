const ORDRE = ["A_FAIRE", "EN_COURS", "TERMINE"];

function creerBouton(texte, action) {
  const bouton = document.createElement("button");
  bouton.textContent = texte;
  bouton.addEventListener("click", async () => {
    await action();
    await demarrer();
  });
  return bouton;
}

function creerCarte(tache) {
  const carte = document.createElement("div");
  carte.className = "carte";

  const titre = document.createElement("strong");
  titre.textContent = tache.titre;

  const description = document.createElement("p");
  description.textContent = tache.description ?? "";

  const position = ORDRE.indexOf(tache.statut);
  const actions = document.createElement("div");

  if (position > 0) {
    actions.append(creerBouton("←", () => changerStatut(tache.id, ORDRE[position - 1])));
  }
  if (position < ORDRE.length - 1) {
    actions.append(creerBouton("→", () => changerStatut(tache.id, ORDRE[position + 1])));
  }
  actions.append(creerBouton("Supprimer", () => supprimerTache(tache.id)));

  carte.append(titre, description, actions);
    return carte;
}

function afficherTaches(taches) {
  for (const id of ["A_FAIRE", "EN_COURS", "TERMINE"]) {
    document.getElementById(`col-${id}`).innerHTML = "";
  }

  for (const tache of taches) {
  const colonne = document.getElementById(`col-${tache.statut}`);
  if (!colonne) {
    console.warn("Colonne introuvable pour :", tache);
    continue;
  }
  colonne.appendChild(creerCarte(tache));
}
}

async function demarrer() {
  const taches = await listerTaches();
  afficherTaches(taches);
}

document.getElementById("form-tache").addEventListener("submit", async (event) => {
  event.preventDefault();

  const titre = document.getElementById("champ-titre").value;
  const description = document.getElementById("champ-description").value;

  await creerTache(titre, description, 2);

  event.target.reset();
  await demarrer();
});

demarrer();

