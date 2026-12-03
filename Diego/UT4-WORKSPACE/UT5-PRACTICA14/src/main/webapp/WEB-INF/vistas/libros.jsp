<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Catálogo · Biblioteca</title>
  <link rel="stylesheet" href="<c:url value='/assets/estilos.css'/>">
</head>
<body>
<header><a href="<c:url value='/libros'/>">Biblioteca</a></header>
<main>
  <div class="barra"><h1>Catálogo de libros</h1>
    <a class="accion" href="<c:url value='/libros?accion=nuevo'/>">Nuevo libro</a></div>
  <div class="panel tabla">
    <table>
      <thead><tr><th scope="col">Título</th><th scope="col">Autor</th>
        <th scope="col">Categoría</th><th scope="col">Precio</th><th scope="col">Acciones</th></tr></thead>
      <tbody>
        <c:forEach var="libro" items="${libros}">
          <c:url value="/libros" var="detalle"><c:param name="accion" value="detalle"/><c:param name="id" value="${libro.id}"/></c:url>
          <c:url value="/libros" var="editar"><c:param name="accion" value="editar"/><c:param name="id" value="${libro.id}"/></c:url>
          <tr><td><a href="<c:out value="${detalle}"/>"><c:out value="${libro.titulo}"/></a></td>
            <td><%-- TODO P14 mostrar el nombre del autor con c:out --%></td>
            <td><c:out value="${libro.categoria.nombre}"/></td><td><c:out value="${libro.precio}"/> €</td>
            <td><a href="<c:out value="${editar}"/>">Editar</a></td></tr>
        </c:forEach>
        <c:if test="${empty libros}"><tr><td colspan="5">No hay libros.</td></tr></c:if>
      </tbody>
    </table>
  </div>
</main>
</body>
</html>
