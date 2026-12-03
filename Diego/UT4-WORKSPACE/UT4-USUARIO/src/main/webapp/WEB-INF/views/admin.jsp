<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>EVENTIA | Administración</title><link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css"></head>
<body>
<header class="navbar"><div class="container nav-inner"><a class="brand" href="${pageContext.request.contextPath}/inicio"><span class="brand-mark">E</span> EVENTIA</a><nav class="nav-links"><a href="${pageContext.request.contextPath}/privado/panel">Panel</a></nav></div></header>
<main class="section"><div class="container narrow"><p class="eyebrow accent">Ampliación</p><h1>Zona de administración</h1><p>El filtro ha comprobado dos condiciones: existe una identidad en sesión y su rol es <strong>ADMIN</strong>.</p><p class="notice">Prueba esta misma URL con la cuenta de alumnado. La respuesta esperada es 403.</p></div></main>
</body>
</html>
