<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>EVENTIA | Error</title><link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css"></head>
<body><main class="auth-layout"><section class="auth-card center"><span class="brand-mark">E</span><div class="error-code"><c:out value="${pageContext.errorData.statusCode}"/></div><h1>No se ha podido abrir esta página</h1><c:choose><c:when test="${pageContext.errorData.statusCode == 403}"><p>La identidad existe, pero su rol no permite acceder a este recurso.</p></c:when><c:otherwise><p>Consulta el registro de Tomcat para localizar el detalle técnico.</p></c:otherwise></c:choose><a class="btn btn-secondary" href="${pageContext.request.contextPath}/inicio">Volver al inicio</a></section></main></body>
</html>
