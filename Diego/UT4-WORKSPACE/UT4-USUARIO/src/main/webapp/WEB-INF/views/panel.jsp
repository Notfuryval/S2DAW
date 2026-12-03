<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>EVENTIA | Panel privado</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<header class="navbar"><div class="container nav-inner"><a class="brand" href="${pageContext.request.contextPath}/inicio"><span class="brand-mark">E</span> EVENTIA</a><nav class="nav-links"><span>Hola, <strong><c:out value="${sessionScope.usuarioSesion.nombre}"/></strong></span><a href="${pageContext.request.contextPath}/inicio">Inicio</a></nav></div></header>
<main class="section">
  <div class="container narrow">
    <p class="eyebrow accent">Ruta protegida</p>
    <h1>Panel privado de EVENTIA</h1>
    <p>Esta página solo se ejecuta después de que el filtro haya encontrado una identidad válida en la sesión.</p>
    <dl class="session-data">
      <div><dt>Nombre</dt><dd><c:out value="${sessionScope.usuarioSesion.nombre}"/></dd></div>
      <div><dt>Correo</dt><dd><c:out value="${sessionScope.usuarioSesion.email}"/></dd></div>
      <div><dt>Rol</dt><dd><span class="badge"><c:out value="${sessionScope.usuarioSesion.rol}"/></span></dd></div>
    </dl>
    <div class="actions">
      <c:if test="${sessionScope.usuarioSesion.rol == 'ADMIN'}"><a class="btn btn-primary" href="${pageContext.request.contextPath}/privado/admin">Ampliación de rol</a></c:if>
      <form action="${pageContext.request.contextPath}/logout" method="post"><button class="btn btn-danger" type="submit">Cerrar sesión</button></form>
    </div>
  </div>
</main>
</body>
</html>
