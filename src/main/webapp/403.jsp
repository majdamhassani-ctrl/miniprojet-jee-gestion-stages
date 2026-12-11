<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Accès refusé</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="contenu">
    <h1>403 - Accès refusé</h1>
    <p>Vous n'avez pas le droit d'accéder à cette page.</p>
    <a href="${pageContext.request.contextPath}/app/dashboard">
        Retour au tableau de bord
    </a>
</div>

</body>
</html>