<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!doctype html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>EVENTIA | Iniciar sesión</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
	<header class="navbar">
		<div class="container nav-inner">
			<a class="brand" href="${pageContext.request.contextPath}/inicio"><span
				class="brand-mark">E</span> EVENTIA</a>
			<nav class="nav-links">
				<a href="${pageContext.request.contextPath}/inicio">Zona pública</a>
			</nav>
		</div>
	</header>
	<main class="auth-layout">
		<section class="auth-card">
			<p class="eyebrow accent">Acceso a EVENTIA</p>
			<h1>Iniciar sesión</h1>
			<p>La contraseña se compara con un hash almacenado en Oracle.
				Nunca se guarda la contraseña en claro.</p>
			<c:if test="${param.motivo == 'acceso'}">
				<div class="notice error">Debes iniciar sesión para entrar en
					esa ruta.</div>
			</c:if>
			<c:if test="${param.salida == '1'}">
				<div class="notice success">La sesión se ha cerrado
					correctamente.</div>
			</c:if>
			<c:if test="${not empty error}">
				<div class="notice error">
					<c:out value="${error}" />
				</div>
			</c:if>
			<form action="${pageContext.request.contextPath}/login" method="post"
				class="form-card">
				<div class="field">
					<label for="email">Correo electrónico</label><input id="email"
						name="email" type="email" autocomplete="username" required
						value="<c:out value='${email}'/>">
				</div>
				<div class="field">
					<label for="password">Contraseña</label><input id="password"
						name="password" type="password" autocomplete="current-password"
						required>
				</div>
				<button class="btn btn-secondary full" type="submit">Entrar</button>
			</form>
			<div class="demo-credentials">
				<strong>Cuentas de demostración</strong>
				<code>alumno@eventia.test / Evento2026!</code>
				<code>admin@eventia.test / Admin2026!</code>
			</div>
		</section>
	</main>
</body>
</html>
