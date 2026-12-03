<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>EVENTIA | Estado y sesiones</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<header class="navbar">
  <div class="container nav-inner">
    <a class="brand" href="${pageContext.request.contextPath}/inicio"><span class="brand-mark">E</span> EVENTIA</a>
    <nav class="nav-links">
      <a href="${pageContext.request.contextPath}/demo/contador">Demo de sesión</a>
      <a class="btn btn-secondary" href="${pageContext.request.contextPath}/login">Iniciar sesión</a>
    </nav>
  </div>
</header>
<main>
  <section class="hero compact">
    <div class="container hero-content">
      <p class="eyebrow">UT4 Estado sesiones y autenticación</p>
      <h1>Una petición termina pero la identidad puede continuar</h1>
      <p>Observa cómo Tomcat relaciona varias peticiones mediante una sesión y protege una zona privada.</p>
      <div class="hero-actions">
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/demo/contador">Abrir contador</a>
        <a class="btn btn-ghost" href="${pageContext.request.contextPath}/privado/panel">Probar ruta privada</a>
      </div>
    </div>
  </section>
  <section class="section">
    <div class="container cards-three">
      <article class="info-card"><span class="step-number">1</span><h2>Sin estado</h2><p>Cada petición HTTP llega como una operación independiente.</p></article>
      <article class="info-card"><span class="step-number">2</span><h2>Sesión</h2><p>Tomcat conserva datos en el servidor y el navegador envía JSESSIONID.</p></article>
      <article class="info-card"><span class="step-number">3</span><h2>Filtro</h2><p>La ruta privada se comprueba antes de ejecutar su servlet.</p></article>
    </div>
  </section>
</main>
<footer class="footer"><div class="container footer-inner"><strong>EVENTIA</strong><span>Práctica reducida de autenticación</span><span>DWES 2.º DAW</span></div></footer>
</body>
</html>
