<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Formulario · Órdenes de taller</title>
  <link rel="stylesheet" href="<c:url value='/assets/estilos.css'/>">
</head>
<body>
<header><a href="<c:url value='/ordenes'/>">Órdenes de taller</a></header>
<main>
  <h1>${empty orden ? 'Nueva orden' : 'Editar orden'}</h1>
  <form class="panel" method="post" action="<c:url value='/ordenes'/>">
    <input type="hidden" name="accion" value="${empty orden ? 'insertar' : 'actualizar'}">
    <c:if test="${not empty orden}"><input type="hidden" name="id" value="<c:out value="${orden.id}"/>"></c:if>
    <div class="campos">
      <label>Descripción <input required name="descripcion" maxlength="120" value="<c:out value="${orden.descripcion}"/>"></label>
      <label>Importe <input required name="importe" inputmode="decimal" value="<c:out value="${orden.importe}"/>"></label>
      <c:choose>
        <c:when test="${empty orden}">
          <label>Taller <select name="tallerId" required>
            <option value="">Selecciona un taller</option>
            <c:forEach var="taller" items="${talleres}">
              <option value="<c:out value="${taller.id}"/>"><c:out value="${taller.nombre}"/></option>
            </c:forEach>
          </select></label>
        </c:when>
        <c:otherwise><p>Taller asignado · <c:out value="${orden.taller.nombre}"/></p></c:otherwise>
      </c:choose>
    </div>
    <div class="acciones"><button type="submit">Guardar</button>
      <a href="<c:url value='/ordenes'/>">Cancelar</a></div>
  </form>
</main>
</body>
</html>
