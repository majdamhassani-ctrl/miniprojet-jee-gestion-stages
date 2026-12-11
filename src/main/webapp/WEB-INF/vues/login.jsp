<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vues/entete.jspf" %>
<%@ page import="ma.est.gestionstages.web.Html" %>

<div class="auth">

    <section class="auth-visuel">
        <div class="marque">
            <img src="${pageContext.request.contextPath}/img/logo.svg" alt="">
            <span>Gestion<b>Stages</b></span>
        </div>
        <h2>Trouvez et gérez vos stages en toute simplicité.</h2>
        <p>Une seule plateforme pour suivre les entreprises partenaires, les offres de stage et vos candidatures.</p>
        <ul>
            <li>Consultez les offres des entreprises partenaires</li>
            <li>Déposez et suivez vos candidatures</li>
            <li>Un espace sécurisé pour chaque utilisateur</li>
        </ul>
    </section>

    <section class="auth-form">
        <div>
            <h1>Connexion</h1>
            <p class="sous-titre">Connectez-vous à votre espace.</p>

            <% if (request.getAttribute("erreur") != null) { %>
                <p class="erreur">${Html.esc(erreur)}</p>
            <% } %>

            <form method="post" action="${pageContext.request.contextPath}/app/login">
                <label for="email">Adresse e-mail</label>
                <input name="email" id="email" type="email" placeholder="nom@exemple.ma" required autofocus>

                <label for="motDePasse">Mot de passe</label>
                <input name="motDePasse" id="motDePasse" type="password" placeholder="••••••••" required>

                <button class="bouton">Se connecter</button>
            </form>
        </div>
    </section>

</div>

<%@ include file="/WEB-INF/vues/pied.jspf" %>