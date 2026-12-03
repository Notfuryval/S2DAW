from pathlib import Path

carpeta = Path('datos')
carpeta.mkdir(exist_ok=True)

archivos = [a for a in carpeta.iterdir() if a.is_file()]
mayor = None

for archivo in sorted(archivos):
    tamano = archivo.stat().st_size
    print(f'{archivo.name:25} {tamano / 1024:8.1f} KB')
    if mayor is None or tamano > mayor.stat().st_size:
        mayor = archivo

if mayor is None:
    print('No hay archivos')
else:
    print(f'El más grande es {mayor.name} ({mayor.stat().st_size / 1024:.1f} KB)')
