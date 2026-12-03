<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!doctype html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>EVENTIA | Formulario</title>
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
<div class="section-head">
<div>
<p class="eyebrow" style="color:#5b35d5">Gestión de agenda</p>
<h1>
<c:choose>
<c:when test="${modo == 'actualizar'}">Editar evento</c:when>
<c:otherwise>Nuevo evento</c:otherwise>
</c:choose>
</h1>
<p>Completa la ficha. Los campos marcados son obligatorios.</p>
</div>
</div>
<c:if test="${not empty errorGlobal}">
<div class="notice error">
<strong>No se ha podido guardar.</strong> <c:out value="${errorGlobal}"/>
</div>
</c:if>
<c:if test="${not empty errores}">
<div class="summary">
<strong>Revisa el formulario.</strong> Hay <c:out value="${fn:length(errores)}"/> campos pendientes.</div>
</c:if>
<div class="form-shell">
<%-- TODO J07: Enviar al servlet por POST usando contextPath. --%>
<form class="form-card" action="#" method="get" novalidate>
<%-- TODO J08: Enviar accion según modo crear o actualizar. --%>
<%-- TODO J09: Enviar el id oculto solo al editar. --%>
<div class="form-grid">
<div class="field full">
<label for="nombre">Nombre</label>
<input id="nombre" name="nombre" maxlength="160" required value="<c:out value='${valores.nombre}'/>">
<c:if test="${not empty errores.nombre}">
<span class="field-error">
<c:out value="${errores.nombre}"/>
</span>
</c:if>
</div>
<div class="field full">
<label for="descripcion">Descripción</label>
<textarea id="descripcion" name="descripcion" maxlength="1500" required>
<c:out value="${valores.descripcion}"/>
</textarea>
<c:if test="${not empty errores.descripcion}">
<span class="field-error">
<c:out value="${errores.descripcion}"/>
</span>
</c:if>
</div>
<div class="field">
<label for="fecha">Fecha</label>
<input id="fecha" type="date" name="fecha" required value="${valores.fecha}">
<c:if test="${not empty errores.fecha}">
<span class="field-error">
<c:out value="${errores.fecha}"/>
</span>
</c:if>
</div>
<div class="field">
<label for="precio">Precio</label>
<input id="precio" type="number" name="precio" min="0" step="0.01" required value="${valores.precio}">
<c:if test="${not empty errores.precio}">
<span class="field-error">
<c:out value="${errores.precio}"/>
</span>
</c:if>
</div>
<div class="field full">
<label for="imagen">Ruta de imagen</label>
<input id="imagen" name="imagen" required value="<c:out value='${valores.imagen}'/>">
<c:if test="${not empty errores.imagen}">
<span class="field-error">
<c:out value="${errores.imagen}"/>
</span>
</c:if>
</div>
<div class="field">
<label for="categoriaId">Categoría</label>
<select id="categoriaId" name="categoriaId" required>
<option value="">Selecciona una categoría</option>
<%-- Iteración y selección proporcionadas. --%>
<c:forEach var="categoria" items="${categorias}">
<option value="${categoria.id}" ${valores.categoriaId == categoria.id ? 'selected' : ''}>
<%-- TODO J10: Sustituir el texto provisional por categoria.nombre usando c:out. --%>
Categoría pendiente
</option>
</c:forEach>
</select>
<c:if test="${not empty errores.categoriaId}">
<span class="field-error">
<c:out value="${errores.categoriaId}"/>
</span>
</c:if>
</div>
<div class="field">
<label for="lugarId">Lugar</label>
<select id="lugarId" name="lugarId" required>
<option value="">Selecciona un lugar</option>
<c:forEach var="lugar" items="${lugares}">
<option value="${lugar.id}" ${valores.lugarId == lugar.id ? 'selected' : ''}>
<%-- TODO J11: Sustituir el texto provisional por nombre y ciudad de lugar usando c:out. --%>
Lugar pendiente
</option>
</c:forEach>
</select>
<c:if test="${not empty errores.lugarId}">
<span class="field-error">
<c:out value="${errores.lugarId}"/>
</span>
</c:if>
</div>
<div class="field full">
<label class="check">
<%-- J12 proporcionado: conserva marcado y desmarcado en edición y errores. --%>
<input type="checkbox" name="destacado" value="true" ${valores.destacado == 'true' ? 'checked' : ''}> Mostrar como evento destacado</label>
</div>
</div>
<div class="actions">
<button class="btn btn-secondary" type="submit">Guardar evento</button>
<a class="btn btn-ghost" href="${pageContext.request.contextPath}/eventos">Cancelar</a>
</div>
</form>
<aside class="side-card">
<h2>Vista previa</h2>
<div class="preview">
<img src="${pageContext.request.contextPath}${empty valores.imagen ? '/assets/img/eventos/indie-horizon.webp' : valores.imagen}" alt="Vista previa">
</div>
<p class="meta">Las imágenes disponibles se encuentran en <strong>/assets/img/eventos/</strong>.</p>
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
