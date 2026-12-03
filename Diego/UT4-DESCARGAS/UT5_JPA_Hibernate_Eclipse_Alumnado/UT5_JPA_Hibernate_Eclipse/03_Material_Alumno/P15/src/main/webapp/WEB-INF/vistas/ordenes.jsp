<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Listado · Órdenes de taller</title>
  <link rel="stylesheet" href="<c:url value='/assets/estilos.css'/>">
</head>
<body>
<header><a href="<c:url value='/ordenes'/>">Órdenes de taller</a></header>
<main>
  <div class="barra"><h1>Órdenes de taller</h1>
    <a class="accion" href="<c:url value='/ordenes?accion=nueva'/>">Nueva orden</a></div>
  <div class="panel tabla"><table>
    <thead><tr><th scope="col">Descripción</th><th scope="col">Taller</th><th scope="col">Importe</th></tr></thead>
    <tbody><c:forEach var="orden" items="${ordenes}">
      <c:url value="/ordenes" var="detalle"><c:param name="accion" value="detalle"/><c:param name="id" value="${orden.id}"/></c:url>
      <tr><td><a href="<c:out value="${detalle}"/>"><c:out value="${orden.descripcion}"/></a></td>
        <td><c:out value="${orden.taller.nombre}"/></td><td><c:out value="${orden.importe}"/> €</td></tr>
    </c:forEach>
    <c:if test="${empty ordenes}"><tr><td colspan="3">No hay órdenes.</td></tr></c:if>
    </tbody>
  </table></div>
</main>
</body>
</html>
