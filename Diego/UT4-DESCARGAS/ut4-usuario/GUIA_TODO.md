# Mapa de trabajo

El proyecto compila y permite abrir la zona pública y la demostración. La autenticación y la protección están incompletas de forma deliberada.

- `TODO 1`, `TODO 2` y `TODO 3`: `controller/LoginServlet.java`.
- `TODO 4`: `controller/LogoutServlet.java`.
- `TODO 5` y ampliación `R1`: `filtro/AutenticacionFilter.java`.

Sigue el orden del documento del alumnado. No cambies los nombres `usuarioSesion`, `/privado/panel` ni `/login?motivo=acceso`, porque las JSP y las comprobaciones utilizan esos contratos.

No elimines el bloque `Class.forName("oracle.jdbc.OracleDriver")` de `conexion.ConnectionFactory`.
