# UT5 JPA e Hibernate con Eclipse

IES Azarquiel · DWES 0613 · 2.º DAW · 30 horas

## Abrir el itinerario

1. Descomprime el paquete en una ruta corta, por ejemplo `C:\DWES\UT5`. Abre **UT5_00_Preparacion_Entorno_Eclipse.docx**, en `01_Documentacion`.
2. Usa Eclipse IDE for Enterprise Java and Web Developers, JDK 17 y Maven. En **File → Import… → Maven → Existing Maven Projects**, elige la carpeta `03_Material_Alumno/P01`. Para recuperar un hito, importa su carpeta en un espacio de trabajo separado o cierra y retira el proyecto anterior de la vista, conservando sus archivos.
3. Usa el manual **UT5_02_Practicas_Guiadas_P01_P14.docx**. Trabaja sobre la misma copia de consola de P01 a P13 y guarda un commit por hito. Los proyectos por práctica sirven como puntos de recuperación y para incorporar los archivos nuevos o actualizados.
4. P14 tiene su propio WAR con Biblioteca y P15 otro WAR con Taller. En P14 conserva el controlador, las rutas, las JSP, los estilos y el esquema web. P15 tiene un enunciado independiente.

## Preparar Oracle

Usa el usuario de prácticas y las tres variables `DWES_ORACLE_URL`, `DWES_ORACLE_USER` y `DWES_ORACLE_PASSWORD`. Eclipse hereda las variables de Windows al arrancar. También puedes añadirlas a la configuración local de cada ejecución, incluida la de Tomcat. Los valores reales se quedan en tu equipo.

| Prácticas | Scripts en `02_Recursos_Comunes/SQL` |
|---|---|
| P01–P13 | Ejecuta 01 y 02 una vez para crear y cargar el laboratorio. Ejecuta 03 para comprobar. |
| P14 | Reutiliza `LIBRO`, `AUTOR` y `CATEGORIA` si ya existen y verifica con 06. Para un esquema vacío, prepara 04 y 05 antes de 06. |
| P15 | Prepara 07 y 08 una vez y usa 09 para comprobar. |

Java 17, Jakarta Persistence 3.2.0, Hibernate ORM 7.2.1.Final, ojdbc11 21.11.0.0 y Oracle Database 19c o posterior para el dialecto del curso. Los WAR usan Tomcat 10.1, Servlet 6.0, JSP y Jakarta Tags 3.0.
