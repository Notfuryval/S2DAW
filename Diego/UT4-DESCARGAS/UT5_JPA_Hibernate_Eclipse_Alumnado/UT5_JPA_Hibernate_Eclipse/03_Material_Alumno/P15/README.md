# P15 Práctica individual Órdenes de taller

Proyecto de partida del alumnado. Completa el mapeo de Orden y cinco métodos de OrdenDAOJpa según el enunciado individual. El main de verificación está preparado.

## Abrir en Eclipse

1. Selecciona **File → Import… → Maven → Existing Maven Projects**.
2. En **Root Directory**, elige esta carpeta, marca su `pom.xml` y pulsa **Finish**.
3. Comprueba **JRE System Library [JavaSE-17]**. Usa **Maven → Update Project…** si cambias el POM.

## Ejecutar y comprobar

Con Tomcat 10.1 y Java 17, añade el módulo en **Servers → Add and Remove…**, publica y abre <http://localhost:8080/ut5-taller/ordenes>. Verifica el context root del módulo en Eclipse.

Alternativa en el proyecto: ejecuta `mvn package` y despliega `target/ut5-taller.war` en Tomcat 10.1. El proceso de Tomcat debe recibir DWES_ORACLE_URL, DWES_ORACLE_USER y DWES_ORACLE_PASSWORD.

Prepara 07 y 08 una vez y usa 09 para comprobar. Ejecuta `es.azarquiel.dwes.pruebas.PruebaOrdenDAO` como **Java Application** para verificar el DAO.

Consulta «Enunciado independiente P15» y «Preparación del entorno Eclipse» en `../../01_Documentacion`.
