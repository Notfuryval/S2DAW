<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="codigo" value="${pageContext.errorData.statusCode}"/>
<!doctype html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>EVENTIA | Error</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<main class="error-page">
<section class="error-card">
<span class="brand-mark" style="margin:auto">E</span>
<div class="error-code">
<c:out value="${codigo}"/>
</div>
<c:choose>
<c:when test="${codigo == 400}">
<h1>La petición necesita una revisión</h1>
<p>Comprueba el identificador o los parámetros enviados.</p>
</c:when>
<c:when test="${codigo == 404}">
<h1>Ese evento no está disponible</h1>
<p>Puede haber cambiado o ya no existir.</p>
</c:when>
<c:otherwise>
<h1>No hemos podido completar la operación</h1>
<p>El detalle técnico se ha registrado en el servidor.</p>
</c:otherwise>
</c:choose>
<p class="technical">Código de diagnóstico disponible en el registro de Tomcat.</p>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/eventos">Volver a la agenda</a>
</section>
</main>
</body>
</html>
