import logging
from datetime import datetime
from pathlib import Path

# resultados/ no se sube a GitHub, así que puede no existir tras clonar
Path('resultados').mkdir(exist_ok=True)

fecha = datetime.now().strftime('%Y-%m-%d %H:%M:%S')

with open('resultados/app.log', 'a', encoding='utf-8') as archivo:
    archivo.write(f'[{fecha}] [INFO] Aplicación iniciada\n')
    archivo.write(f'[{fecha}] [ERROR] No se pudo conectar con el servidor\n')

# Lo mismo con el módulo estándar logging
logging.basicConfig(
    filename='resultados/app_logging.log',
    encoding='utf-8',
    level=logging.INFO,
    format='[%(asctime)s] [%(levelname)s] %(message)s',
    datefmt='%Y-%m-%d %H:%M:%S',
)
logging.info('Aplicación iniciada')
logging.error('No se pudo conectar con el servidor')

# Comparación:
# - A mano: la fecha, el formato y la apertura del archivo los programamos nosotros.
# - logging: ya lo trae hecho, tiene más niveles (DEBUG, WARNING, CRITICAL),
#   permite filtrar por nivel y enviar los mensajes a consola, archivo, etc.
