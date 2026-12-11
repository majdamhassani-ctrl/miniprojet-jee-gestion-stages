
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %><%@ include file="/WEB-INF/vues/entete.jspf" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.est.gestionstages.model.Entreprise" %>
<%@ page import="ma.est.gestionstages.web.Html" %>
<% List<Entreprise> entreprises = (List<Entreprise>) request.getAttribute("entreprises"); %>

<div class="page-tete">
    <div>
        <h1>Entreprises</h1>
        <p>Les entreprises partenaires qui proposent des stages.</p>
    </div>
    <a class="bouton" href="${pageContext.request.contextPath}/app/entreprises/formulaire">+ Ajouter une entreprise</a>
</div>

<% if (request.getAttribute("flash") != null) { %>
    <p class="succes">${Html.esc(flash)}</p>
<% } %>

<% if (entreprises.isEmpty()) { %>
    <div class="vide">Aucune entreprise enregistrée pour le moment.</div>
<% } else { %>
<div class="tableau">
<table>
    <thead>
        <tr><th>Nom</th><th>Adresse</th><th>Email</th><th>Actions</th></tr>
    </thead>
    <tbody>
    <% for (Entreprise e : entreprises) { pageContext.setAttribute("e", e); %>
        <tr>
            <td class="fort">${Html.esc(e.nom)}</td>
            <td class="doux">${Html.esc(e.adresse)}</td>
            <td>${Html.esc(e.email)}</td>
            <td>
                <div class="actions">
                    <a href="${pageContext.request.contextPath}/app/entreprises/formulaire?id=${e.id}">Modifier</a>
                    <form method="post" action="${pageContext.request.contextPath}/app/entreprises/supprimer"
                          class="confirmer" data-message="Supprimer « ${Html.esc(e.nom)} » ?">
                        <input type="hidden" name="id" value="${e.id}">
                        <button class="danger">Supprimer</button>
                    </form>
                </div>
            </td>
        </tr>
    <% } %>
    </tbody>
</table>
</div>
<% } %>

<%@ include file="/WEB-INF/vues/pied.jspf" %>