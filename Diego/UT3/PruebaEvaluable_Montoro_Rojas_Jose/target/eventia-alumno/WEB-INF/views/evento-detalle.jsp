<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>EVENTIA | Detalle</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<header class="navbar">
<div class="container nav-inner">
<a class="brand" href="${pageContext.request.contextPath}/eventos">
<span class="brand-mark">E</span>
<span>EVENTIA</span>
</a>
<nav class="nav-links">
<a href="${pageContext.request.contextPath}/eventos">Explorar</a>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/eventos?accion=nuevo">Publicar evento</a>
</nav>
</div>
</header>
<main class="section">
<div class="container">
<div class="detail">
<div>
<div class="detail-media">
<img src="${pageContext.request.contextPath}${evento.imagen}" alt="Imagen de ${evento.nombre}">
</div>
<section class="section" style="padding-bottom:0">
<span class="badge">
<c:out value="${evento.categoria.nombre}"/>
</span>
<h2>Sobre esta experiencia</h2>
<p>
<c:out value="${evento.descripcion}"/>
</p>
</section>
</div>
<aside class="detail-panel">
<c:if test="${evento.destacado}">
<span class="featured" style="position:static">Selección EVENTIA</span>
</c:if>
<h1>
<c:out value="${evento.nombre}"/>
</h1>
<div class="facts">
<div class="fact">
<span>Fecha</span>
<strong>
<c:out value="${evento.fecha}"/>
</strong>
</div>
<div class="fact">
<span>Lugar</span>
<strong>
<c:out value="${evento.lugar.nombre}"/>
</strong>
<small>
<c:out value="${evento.lugar.direccion}"/> · <c:out value="${evento.lugar.ciudad}"/>
</small>
</div>
<div class="fact">
<span>Precio</span>
<strong>
<c:out value="${evento.precio}"/> €</strong>
</div>
</div>
<div class="actions">
<%-- TODO J13: Construir enlace a editar para el evento actual. --%>
<a class="btn btn-secondary" href="#">Editar</a>
<a class="btn btn-ghost" href="${pageContext.request.contextPath}/eventos">Volver</a>
</div>
<%-- TODO J14: Crear formulario POST a eventos con accion eliminar e id ocultos; conservar botón de borrado. --%>
<div class="danger-zone">
<button class="btn btn-danger" type="button">Eliminar evento</button>
</div>
</aside>
</div>
</div>
</main>
<footer class="footer">
<div class="container footer-inner">
<strong>EVENTIA</strong>
<span>Experiencias para salir de la rutina</span>
<span>Proyecto académico DWES</span>
</div>
</footer>
</body>
</html>
