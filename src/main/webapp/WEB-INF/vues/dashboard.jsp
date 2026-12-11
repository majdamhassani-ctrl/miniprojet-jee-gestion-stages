<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vues/entete.jspf" %>

<%@ page import="ma.est.gestionstages.web.Html" %>

<div class="page-header">
    <h1>Tableau de bord</h1>
    <p>
        Bienvenue,
        <strong>${Html.esc(sessionScope.user.nom)}</strong>
        (${Html.esc(sessionScope.user.role)})
    </p>
</div>

<div class="cartes">

    <a class="carte" href="${pageContext.request.contextPath}/app/entreprises">
        <div class="icone-carte">E</div>
        <span class="nombre">${nbEntreprises}</span>
        <h3>Entreprises</h3>
        <p>Consulter les entreprises</p>
    </a>

    <a class="carte" href="${pageContext.request.contextPath}/app/offres">
        <div class="icone-carte">O</div>
        <span class="nombre">${nbOffres}</span>
        <h3>Offres</h3>
        <p>Consulter les offres de stage</p>
    </a>

    <a class="carte" href="${pageContext.request.contextPath}/app/candidatures">
        <div class="icone-carte">C</div>
        <span class="nombre">${nbCandidatures}</span>
        <h3>Candidatures</h3>
        <p>Consulter les candidatures</p>
    </a>

</div>

<%@ include file="/WEB-INF/vues/pied.jspf" %>
