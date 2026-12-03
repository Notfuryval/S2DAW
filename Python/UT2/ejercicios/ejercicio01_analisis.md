# Práctica 1 · Dónde guardar cada dato

## Programa de gestión de equipos

| Dato | Dónde | Por qué |
|---|---|---|
| Nombre del equipo | Base de datos | Identifica al equipo, debe persistir y se consulta desde varios sitios |
| IP | Base de datos | Va ligada al equipo y no debería repetirse; la BD puede impedirlo |
| Usuario asignado | Base de datos | Relaciona equipos con usuarios y cambia con el tiempo; además es un dato personal que conviene proteger |
| Estado | Base de datos | Lo actualizan varias personas (concurrencia) y se filtra por él |

En un programa pequeño de un solo usuario bastaría un **CSV** (una fila por equipo) o un **JSON**.
Una **variable** solo sirve mientras el programa se ejecuta (por ejemplo, el equipo que se está editando)
y un **TXT** serviría para el historial de cambios, no para los datos.

## Formato para cada caso

- **(a) Registro de errores del servidor:** TXT/LOG. Se añade una línea al final por cada error y se lee con cualquier editor.
- **(b) Respuesta de una API al frontend:** JSON. Es el formato habitual de las APIs REST y JavaScript lo entiende directamente.
- **(c) Informe mensual para el gerente:** Excel. Permite tablas con formato, filtros y gráficos sin saber programar.
