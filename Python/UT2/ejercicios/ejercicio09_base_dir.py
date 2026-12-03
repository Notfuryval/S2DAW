from pathlib import Path

BASE_DIR = Path(__file__).resolve().parent.parent  # raíz del proyecto
carpeta = BASE_DIR / 'datos'
extension = input('Extensión (.csv, .json...): ').strip().lower()

# Admite tanto 'csv' como '.csv'
extension = '.' + extension.lstrip('.')

archivos = sorted(carpeta.glob(f'*{extension}'))

for archivo in archivos:
    print(archivo.name)

if not archivos:
    print(f'No hay archivos {extension}')
