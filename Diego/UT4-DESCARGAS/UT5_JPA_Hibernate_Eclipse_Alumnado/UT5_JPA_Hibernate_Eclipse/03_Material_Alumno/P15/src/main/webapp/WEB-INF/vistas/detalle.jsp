<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Detalle · Órdenes de taller</title>
  <link rel="stylesheet" href="<c:url value='/assets/estilos.css'/>">
</head>
<body>
<header><a href="<c:url value='/ordenes'/>">Órdenes de taller</a></header>
<main>
  <h1><c:out value="${orden.descripcion}"/></h1>
  <dl class="panel"><dt>Taller</dt><dd><c:out value="${orden.taller.nombre}"/></dd>
    <dt>Importe</dt><dd><c:out value="${orden.importe}"/> €</dd></dl>
  <c:url value="/ordenes" var="editar"><c:param name="accion" value="editar"/><c:param name="id" value="${orden.id}"/></c:url>
  <div class="acciones">
    <a class="accion secundaria" href="<c:out value="${editar}"/>">Editar orden</a>
    <form method="post" action="<c:url value='/ordenes'/>">
      <input type="hidden" name="accion" value="eliminar">
      <input type="hidden" name="id" value="<c:out value="${orden.id}"/>">
      <button class="peligro" type="submit">Eliminar orden</button>
    </form>
  </div>
</main>
</body>
</html>
