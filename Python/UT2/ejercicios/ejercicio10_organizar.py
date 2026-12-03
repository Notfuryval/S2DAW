import shutil
from pathlib import Path

BASE_DIR = Path(__file__).resolve().parent.parent  # raíz del proyecto


def organizar_por_extension(origen):
    for tipo in ('csv', 'json', 'txt'):
        destino = BASE_DIR / 'resultados' / tipo
        destino.mkdir(parents=True, exist_ok=True)

        for archivo in origen.glob(f'*.{tipo}'):
            copia = destino / archivo.name
            # shutil.copy sobrescribe sin avisar, por eso se comprueba antes
            if copia.exists():
                print(f'{archivo.name} ya existe en {tipo}/, no se copia')
            else:
                shutil.copy(archivo, copia)
                print(f'{archivo.name} copiado a {tipo}/')


organizar_por_extension(BASE_DIR / 'datos')
