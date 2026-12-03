# P14 Migración de Biblioteca web

Proyecto de partida del alumnado. Comprueba JDBC, completa las dos lecturas JPA y los tres puntos de JSP, compara ambos modos y cambia el valor por defecto.

## Abrir en Eclipse

1. Selecciona **File → Import… → Maven → Existing Maven Projects**.
2. En **Root Directory**, elige esta carpeta, marca su `pom.xml` y pulsa **Finish**.
3. Comprueba **JRE System Library [JavaSE-17]**. Usa **Maven → Update Project…** si cambias el POM.

## Ejecutar y comprobar

Con Tomcat 10.1 y Java 17, añade el módulo en **Servers → Add and Remove…**, publica y abre <http://localhost:8080/ut5-biblioteca/libros>. Verifica el context root del módulo en Eclipse.

Alternativa en el proyecto: ejecuta `mvn package` y despliega `target/ut5-biblioteca.war` en Tomcat 10.1. El proceso de Tomcat debe recibir DWES_ORACLE_URL, DWES_ORACLE_USER y DWES_ORACLE_PASSWORD.

`DWES_PERSISTENCIA` admite `jdbc` o `jpa` y el valor inicial de esta versión es `jdbc`. Reinicia Tomcat después de cambiarlo. Reutiliza el esquema Biblioteca y comprueba con 06. En un esquema vacío prepara 04 y 05 antes de 06.

Consulta «Manual de prácticas guiadas P01–P14» y «Preparación del entorno Eclipse» en `../../01_Documentacion`.
