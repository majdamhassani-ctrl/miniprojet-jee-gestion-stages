<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vues/entete.jspf" %>
<%@ page import="java.util.List, ma.est.gestionstages.model.Candidature, ma.est.gestionstages.web.Html" %>

<%
    List<Candidature> candidatures =
        (List<Candidature>) request.getAttribute("candidatures");
%>

<div class="page-tete">
    <div>
        <h1>Candidatures</h1>
        <p>Le suivi des candidatures déposées sur les offres de stage.</p>
    </div>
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

<% if (candidatures == null || candidatures.isEmpty()) { %>

    <div class="vide">
        Aucune candidature enregistrée pour le moment.
    </div>

<% } else { %>

    <div class="tableau">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Utilisateur (ID)</th>
                    <th>Offre (ID)</th>
                    <th>Date</th>
                    <th>Statut</th>

                    <% if (admin) { %>
                        <th>Actions</th>
                    <% } %>
                </tr>
            </thead>

            <tbody>
                <% for (Candidature c : candidatures) { %>
                    <tr>

                        <td class="doux">
                            <%= c.getId() %>
                        </td>

                        <td>
                            <%= c.getUtilisateurId() %>
                        </td>

                        <td>
                            <%= c.getOffreId() %>
                        </td>

                        <td>
                            <%= c.getDateCandidature() %>
                        </td>

                        <td>
                            <span class="badge"
                                  data-statut="<%= Html.esc(c.getStatut()) %>">
                                <%= Html.esc(c.getStatut()) %>
                            </span>
                        </td>

                        <% if (admin) { %>
                            <td>
                                <div class="actions">

                                    <form method="post"
                                          action="${pageContext.request.contextPath}/app/candidatures/statut">

                                        <input type="hidden"
                                               name="id"
                                               value="<%= c.getId() %>">

                                        <input type="hidden"
                                               name="action"
                                               value="accepter">

                                        <button type="submit" class="bouton">
                                            Accepter
                                        </button>
                                    </form>

                                    <form method="post"
                                          action="${pageContext.request.contextPath}/app/candidatures/statut">

                                        <input type="hidden"
                                               name="id"
                                               value="<%= c.getId() %>">

                                        <input type="hidden"
                                               name="action"
                                               value="refuser">

                                        <button type="submit" class="danger">
                                            Refuser
                                        </button>
                                    </form>

                                </div>
                            </td>
                        <% } %>

                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>

<% } %>

<%@ include file="/WEB-INF/vues/pied.jspf" %>