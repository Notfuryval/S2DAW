<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Detalle · Biblioteca</title>
  <link rel="stylesheet" href="<c:url value='/assets/estilos.css'/>">
</head>
<body>
<header><a href="<c:url value='/libros'/>">Biblioteca</a></header>
<main>
  <h1><c:out value="${libro.titulo}"/></h1>
  <dl class="panel">
    <dt>ISBN</dt><dd><c:out value="${libro.isbn}"/></dd>
    <dt>Autor</dt><dd><c:out value="${libro.autor.nombre}"/></dd>
    <dt>Categoría</dt><dd><%-- TODO P14 mostrar el nombre de la categoría --%></dd>
    <dt>Año</dt><dd><c:out value="${libro.anio}"/></dd>
    <dt>Precio</dt><dd><c:out value="${libro.precio}"/> €</dd>
    <dt>Sinopsis</dt><dd><c:out value="${libro.sinopsis}"/></dd>
    <c:if test="${not empty libro.imagen}"><dt>Referencia de portada</dt><dd><c:out value="${libro.imagen}"/></dd></c:if>
  </dl>
  <c:url value="/libros" var="editar"><c:param name="accion" value="editar"/><c:param name="id" value="${libro.id}"/></c:url>
  <div class="acciones">
    <a class="accion secundaria" href="<c:out value="${editar}"/>">Editar libro</a>
    <form method="post" action="<c:url value='/libros'/>">
      <input type="hidden" name="accion" value="eliminar">
      <input type="hidden" name="id" value="<c:out value="${libro.id}"/>">
      <button class="peligro" type="submit">Eliminar libro</button>
    </form>
  </div>
</main>
</body>
</html>
