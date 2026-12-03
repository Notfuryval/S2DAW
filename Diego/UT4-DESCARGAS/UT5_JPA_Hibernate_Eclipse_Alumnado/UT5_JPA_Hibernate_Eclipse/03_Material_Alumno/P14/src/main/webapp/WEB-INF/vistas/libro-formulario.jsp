<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Formulario · Biblioteca</title>
  <link rel="stylesheet" href="<c:url value='/assets/estilos.css'/>">
</head>
<body>
<header><a href="<c:url value='/libros'/>">Biblioteca</a></header>
<main>
  <h1>${empty id ? 'Nuevo libro' : 'Editar libro'}</h1>
  <form class="panel" method="post" action="<c:url value='/libros'/>">
    <c:if test="${not empty error}"><p class="error" role="alert"><c:out value="${error}"/></p></c:if>
    <input type="hidden" name="accion" value="${empty id ? 'insertar' : 'actualizar'}">
    <c:if test="${not empty id}"><input type="hidden" name="id" value="<c:out value="${id}"/>"></c:if>
    <div class="campos">
      <label>Título <input required name="titulo" maxlength="180" value="<c:out value="${form.titulo}"/>"></label>
      <label>ISBN <input required name="isbn" maxlength="20" value="<c:out value="${form.isbn}"/>"></label>
      <label>Año <input required name="anio" type="number" min="1450" max="2100" value="<c:out value="${form.anio}"/>"></label>
      <label>Precio en euros <input required name="precio" inputmode="decimal" value="<c:out value="${form.precio}"/>"></label>
      <label>Autor <select name="autorId" required>
        <option value="">Selecciona un autor</option>
        <c:forEach var="autor" items="${autores}">
          <option value="<c:out value="${autor.id}"/>" <%-- TODO P14 marcar el autor ya seleccionado --%>><c:out value="${autor.nombre}"/></option>
        </c:forEach>
      </select></label>
      <label>Categoría <select name="categoriaId" required>
        <option value="">Selecciona una categoría</option>
        <c:forEach var="categoria" items="${categorias}">
          <option value="<c:out value="${categoria.id}"/>" ${not empty form.categoriaId and categoria.id eq form.categoriaId ? 'selected' : ''}><c:out value="${categoria.nombre}"/></option>
        </c:forEach>
      </select></label>
      <label class="ancho">Referencia de portada <input name="imagen" maxlength="300" value="<c:out value="${form.imagen}"/>"></label>
      <label class="ancho">Sinopsis <textarea name="sinopsis" maxlength="1200" rows="4"><c:out value="${form.sinopsis}"/></textarea></label>
    </div>
    <div class="acciones"><button type="submit">Guardar</button>
      <a href="<c:url value='/libros'/>">Cancelar</a></div>
  </form>
</main>
</body>
</html>
