
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %><%@ include file="/WEB-INF/vues/entete.jspf" %>
<%@ page import="ma.est.gestionstages.web.Html" %>

<div class="page-tete">
    <div>
        <h1>${entreprise.id == 0 ? 'Ajouter' : 'Modifier'} une entreprise</h1>
        <p>Les champs marqués d'une étoile sont obligatoires.</p>
    </div>
</div>

<% if (request.getAttribute("erreur") != null) { %>
    <p class="erreur">${Html.esc(erreur)}</p>
<% } %>

<form method="post" class="formulaire" id="form-entreprise"
      action="${pageContext.request.contextPath}/app/entreprises/enregistrer">
    <input type="hidden" name="id" value="${entreprise.id}">

    <label for="nom">Nom *</label>
    <input name="nom" id="nom" value="${Html.esc(entreprise.nom)}" placeholder="Ex. : OCP">
    <span class="erreur champ" id="err-nom" hidden></span>

    <label for="adresse">Adresse</label>
    <input name="adresse" id="adresse" value="${Html.esc(entreprise.adresse)}" placeholder="Ex. : Casablanca">

    <label for="email">Email</label>
    <input name="email" id="email" value="${Html.esc(entreprise.email)}" placeholder="contact@entreprise.ma">

    <div class="boutons">
        <button class="bouton">Enregistrer</button>
        <a class="bouton secondaire" href="${pageContext.request.contextPath}/app/entreprises">Annuler</a>
    </div>
</form>

<%@ include file="/WEB-INF/vues/pied.jspf" %>