from pathlib import Path

carpeta = Path('datos')
carpeta.mkdir(exist_ok=True)

archivos = [a for a in carpeta.iterdir() if a.is_file()]

for archivo in sorted(archivos):
    print(f'{archivo.name:25} {archivo.suffix}')

print('Total de archivos:', len(archivos))
