<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!doctype html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>EVENTIA | Eventos</title>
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
<section class="hero">
<div class="container hero-content">
<p class="eyebrow">Tu próxima historia empieza aquí</p>
<h1>Planes que merecen salir del calendario</h1>
<p>Conciertos, escena, gastronomía y experiencias seleccionadas en espacios con personalidad.</p>
<div class="hero-actions">
<a class="btn btn-primary" href="#agenda">Ver agenda</a>
<a class="btn btn-ghost" href="${pageContext.request.contextPath}/eventos?accion=nuevo">Crear evento</a>
</div>
</div>
</section>
<main id="agenda" class="section">
<div class="container">
<div class="section-head">
<div>
<p class="eyebrow" style="color:#5b35d5">Agenda EVENTIA</p>
<h2>Encuentra tu próximo plan</h2>
<p>Explora todos los eventos o filtra por categoría.</p>
</div>
</div>

<%-- El controller debe cargar categorias y filtrar eventos por el GET categoriaId.
     Sin categoriaId, debe devolver todos los eventos. --%>
<%-- TODO J01: Generar chips desde categorias con c:forEach, c:url y c:param categoriaId; enlace Todos sin filtro; marcar activo por param.categoriaId. --%>
<%-- Nota de compatibilidad interna: si esta vista se completa o reconstruye automáticamente, añadir data-view="eventia-agenda" al elemento principal del catálogo. --%>
<div class="filter-bar">
<a class="chip" href="${pageContext.request.contextPath}/eventos">Todos</a>
</div>
<%-- TODO J02: Mostrar mensaje solo si existe y escaparlo con c:out. --%>

<%-- TODO J03: Cambiar la condición para mostrar estado vacío cuando no haya eventos. --%>
<c:choose>
<c:when test="${false}">
<div class="empty">
<strong>La agenda está tomando forma</strong>
<p>Todavía no hay eventos publicados.</p>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/eventos?accion=nuevo">Crear el primero</a>
</div>
</c:when>
<c:otherwise>
<%-- TODO J04: Recorrer eventos usando la variable evento para las tarjetas. --%>
<div class="event-grid">
<c:forEach var="evento" items="${null}">
<article class="card">
<div class="card-media">
<img src="${pageContext.request.contextPath}${evento.imagen}" alt="Imagen de ${evento.nombre}">
<span class="badge">
<c:out value="${evento.categoria.nombre}"/>
</span>
<%-- TODO J05: Mostrar la etiqueta Destacado solo cuando proceda. --%>
</div>
<div class="card-body">
<div class="card-date">
<c:out value="${evento.fecha}"/>
</div>
<h3>
<c:out value="${evento.nombre}"/>
</h3>
<p class="meta">
<c:out value="${evento.lugar.nombre}"/> · <c:out value="${evento.lugar.ciudad}"/>
</p>
<div class="card-foot">
<span class="price">
<c:out value="${evento.precio}"/> €</span>
<%-- TODO J06: Construir enlace a detalle con accion e id y contextPath. --%>
<a class="btn btn-ghost" href="#">Ver evento</a>
</div>
</div>
</article>
</c:forEach>
</div>
</c:otherwise>
</c:choose>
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
