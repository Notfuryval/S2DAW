<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>EVENTIA | Contador por sesión</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<header class="navbar"><div class="container nav-inner"><a class="brand" href="${pageContext.request.contextPath}/inicio"><span class="brand-mark">E</span> EVENTIA</a><nav class="nav-links"><a href="${pageContext.request.contextPath}/inicio">Inicio</a><a class="btn btn-secondary" href="${pageContext.request.contextPath}/login">Login</a></nav></div></header>
<main class="section">
  <div class="container narrow">
    <p class="eyebrow accent">Demostración guiada</p>
    <h1>Contador de petición y contador de sesión</h1>
    <p>Recarga la página y compara ambos valores. Después repite la prueba en una ventana privada.</p>
    <div class="counter-grid">
      <article class="counter-card"><span>Ámbito request</span><strong><c:out value="${contadorPeticion}"/></strong><p>Se crea de nuevo en cada petición.</p></article>
      <article class="counter-card"><span>Ámbito session</span><strong><c:out value="${sessionScope.visitas}"/></strong><p>Permanece mientras la sesión sea válida.</p></article>
    </div>
    <dl class="session-data">
      <div><dt>Identificador de sesión en Tomcat</dt><dd><code><c:out value="${idSesion}"/></code></dd></div>
      <div><dt>¿Tomcat considera nueva la sesión?</dt><dd><c:out value="${sesionNueva}"/></dd></div>
    </dl>
    <p class="notice"><strong>Comprueba el navegador.</strong> Abre Herramientas de desarrollo, Application o Almacenamiento, Cookies y localiza <code>JSESSIONID</code>.</p>
    <div class="actions"><a class="btn btn-primary" href="${pageContext.request.contextPath}/demo/contador">Enviar otra petición</a><a class="btn btn-ghost" href="${pageContext.request.contextPath}/inicio">Volver</a></div>
  </div>
</main>
</body>
</html>
