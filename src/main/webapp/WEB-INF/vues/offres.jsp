<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vues/entete.jspf" %>
<%@ page import="java.util.List, ma.est.gestionstages.model.Offre, ma.est.gestionstages.web.Html" %>

<%
    List<Offre> offres = (List<Offre>) request.getAttribute("offres");

    boolean peutGerer = utilisateurCourant != null &&
        ("ADMIN".equals(utilisateurCourant.getRole()) ||
         "ENTREPRISE".equals(utilisateurCourant.getRole()));

    boolean etudiant = utilisateurCourant != null &&
        "ETUDIANT".equals(utilisateurCourant.getRole());
%>

<div class="page-tete">
    <div>
        <h1>Offres de stage</h1>
        <p>Les offres publiées par les entreprises partenaires.</p>
    </div>

    <% if (peutGerer) { %>
        <a class="bouton"
           href="${pageContext.request.contextPath}/app/offres/formulaire">
            + Ajouter une offre
        </a>
    <% } %>
</div>

<% if (request.getAttribute("flash") != null) { %>
    <p class="succes">
        <%= Html.esc(String.valueOf(request.getAttribute("flash"))) %>
    </p>
<% } %>

<% if (request.getAttribute("flashErreur") != null) { %>
    <p class="erreur">
        <%= Html.esc(String.valueOf(request.getAttribute("flashErreur"))) %>
    </p>
<% } %>

<% if (offres == null || offres.isEmpty()) { %>

    <div class="vide">
        Aucune offre enregistrée pour le moment.
    </div>

<% } else { %>

    <div class="tableau">
        <table>
            <thead>
                <tr>
                    <th>Titre</th>
                    <th>Description</th>
                    <th>Date limite</th>
                    <th>Entreprise (ID)</th>

                    <% if (peutGerer || etudiant) { %>
                        <th>Actions</th>
                    <% } %>
                </tr>
            </thead>

            <tbody>
                <% for (Offre o : offres) { %>
                    <tr>
                        <td class="fort">
                            <%= Html.esc(o.getTitre()) %>
                        </td>

                        <td class="doux">
                            <%= Html.esc(o.getDescription()) %>
                        </td>

                        <td>
                            <%= o.getDateLimite() %>
                        </td>

                        <td>
                            <%= o.getEntrepriseId() %>
                        </td>

                        <% if (peutGerer) { %>
                            <td>
                                <div class="actions">

                                    <a href="${pageContext.request.contextPath}/app/offres/formulaire?id=<%= o.getId() %>">
                                        Modifier
                                    </a>

                                    <form method="post"
                                          action="${pageContext.request.contextPath}/app/offres/supprimer"
                                          class="confirmer"
                                          data-message="Supprimer cette offre ?">

                                        <input type="hidden"
                                               name="id"
                                               value="<%= o.getId() %>">

                                        <button type="submit" class="danger">
                                            Supprimer
                                        </button>
                                    </form>

                                </div>
                            </td>

                        <% } else if (etudiant) { %>
                            <td>
                                <form method="post"
                                      action="${pageContext.request.contextPath}/app/candidatures/postuler">

                                    <input type="hidden"
                                           name="offreId"
                                           value="<%= o.getId() %>">

                                    <button type="submit" class="bouton">
                                        Postuler
                                    </button>
                                </form>
                            </td>
                        <% } %>

                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>

<% } %>

<%@ include file="/WEB-INF/vues/pied.jspf" %>