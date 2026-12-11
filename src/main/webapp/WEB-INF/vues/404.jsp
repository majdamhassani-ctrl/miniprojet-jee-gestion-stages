<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Page introuvable</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="contenu">
    <h1>404 - Page introuvable</h1>
    <p>La page demandée n'existe pas.</p>
    <a href="${pageContext.request.contextPath}/app/dashboard">
        Retour au tableau de bord
    </a>
</div>

</body>
</html>