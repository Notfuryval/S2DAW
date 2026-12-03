# P05 Contexto de persistencia y dirty checking

Proyecto de partida del alumnado. Compara referencias, cambio local, flush y lectura independiente. Conserva el título de la semilla.

## Abrir en Eclipse

1. Selecciona **File → Import… → Maven → Existing Maven Projects**.
2. En **Root Directory**, elige esta carpeta, marca su `pom.xml` y pulsa **Finish**.
3. Comprueba **JRE System Library [JavaSE-17]**. Usa **Maven → Update Project…** si cambias el POM.

## Ejecutar y comprobar

Abre `src/main/java/es/azarquiel/dwes/pruebas/PruebaP05.java` y usa **Run As → Java Application**. Para las variables, abre **Run → Run Configurations… → Java Application → Environment** o reinicia Eclipse después de añadirlas en Windows. Usa el usuario preparado con los scripts 01–03.

```text
mvn compile exec:java "-Dexec.mainClass=es.azarquiel.dwes.pruebas.PruebaP05"
```

Importa un único hito de consola por espacio de trabajo. Los trece comparten el mismo artifactId.

Consulta «Manual de prácticas guiadas P01–P14» y «Preparación del entorno Eclipse» en `../../01_Documentacion`.
