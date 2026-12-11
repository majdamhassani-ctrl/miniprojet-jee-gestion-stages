// webapp/js/app.js (UTF-8, chargé avec defer)

// 1) Initiale de l'utilisateur dans la pastille
document.querySelectorAll(".avatar").forEach(function (a) {
    var nom = (a.dataset.nom || "").trim();
    a.textContent = nom ? nom.charAt(0).toUpperCase() : "?";
});

// 2) Met en évidence le lien du menu de la page courante
document.querySelectorAll(".nav a").forEach(function (lien) {
    var chemin = location.pathname;
    if (chemin === lien.pathname || chemin.indexOf(lien.pathname + "/") === 0) {
        lien.classList.add("actif");
    }
});

// 3) Le message de succès disparaît après 5 secondes
document.querySelectorAll(".succes").forEach(function (m) {
    setTimeout(function () {
        m.style.opacity = "0";
        setTimeout(function () { m.remove(); }, 600);
    }, 5000);
});

// 4) Confirmation avant suppression
document.querySelectorAll("form.confirmer").forEach(function (f) {
    f.addEventListener("submit", function (e) {
        if (!confirm(f.dataset.message)) {
            e.preventDefault();
        }
    });
});

// 5) Vérification du formulaire entreprise avant l'envoi
var form = document.getElementById("form-entreprise");
if (form) {
    form.addEventListener("submit", function (e) {
        var nom = document.getElementById("nom").value.trim();
        var err = document.getElementById("err-nom");
        if (nom === "") {
            err.textContent = "Le nom est obligatoire.";
            err.hidden = false;
            e.preventDefault();
        }
    });
}