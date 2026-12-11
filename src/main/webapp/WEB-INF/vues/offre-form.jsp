<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vues/entete.jspf" %>
<%@ page import="ma.est.gestionstages.model.Offre, ma.est.gestionstages.web.Html" %>
<% if (request.getAttribute("offre") == null) { request.setAttribute("offre", new Offre()); } %>

<div class="page-tete">
    <div>
        <h1>${offre.id == 0 ? 'Ajouter' : 'Modifier'} une offre</h1>
        <p>Les champs marqués d'une étoile sont obligatoires.</p>
    </div>
</div>

<% if (request.getAttribute("erreur") != null) { %>
    <p class="erreur">${Html.esc(erreur)}</p>
<% } %>

<form method="post" class="formulaire"
      action="${pageContext.request.contextPath}/app/offres/enregistrer">
    <input type="hidden" name="id" value="${offre.id}">

    <label for="titre">Titre de l'offre *</label>
    <input type="text" name="titre" id="titre" value="${Html.esc(offre.titre)}"
           placeholder="Ex. : Développeur Java" required>

    <label for="description">Description *</label>
    <textarea name="description" id="description" rows="5"
              placeholder="Décrivez l'offre de stage...">${Html.esc(offre.description)}</textarea>

    <label for="dateLimite">Date limite *</label>
    <input type="date" name="dateLimite" id="dateLimite" value="${offre.dateLimite}" required>

    <label for="entrepriseId">ID de l'entreprise *</label>
    <input type="number" name="entrepriseId" id="entrepriseId" min="1" placeholder="Ex. : 1"
           value="${offre.entrepriseId == 0 ? '' : offre.entrepriseId}" required>

    <div class="boutons">
        <button class="bouton">Enregistrer</button>
        <a class="bouton secondaire" href="${pageContext.request.contextPath}/app/offres">Annuler</a>
    </div>
</form>

<%@ include file="/WEB-INF/vues/pied.jspf" %>