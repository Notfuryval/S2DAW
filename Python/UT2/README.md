# UT2 · Acceder y manipular datos con Python

Inventario informático de una empresa. 2.º DAW.

## Puesta en marcha (Windows PowerShell)

```powershell
python -m venv .venv
.venv\Scripts\Activate.ps1
python -m pip install -r requirements.txt
python ejercicios/ejercicio00_hola.py
```

## Estructura

- `datos/`: entradas
- `ejercicios/`: código de las prácticas
- `resultados/`: salidas generadas (no se suben a GitHub)

## Práctica 0: uv frente a venv + pip

Entorno reproducido en una carpeta nueva (`../ut2_uv`):

```powershell
python -m pip install --user uv
python -m uv init
python -m uv add pandas
python -m uv run python -c "import pandas; print(pandas.__version__)"
```

| | venv + pip | uv |
|---|---|---|
| Crear el entorno | A mano (`python -m venv .venv`) y activarlo | Lo crea solo con `uv add` / `uv run`, sin activarlo |
| Instalar | `pip install pandas` | `uv add pandas` |
| Dependencias | `requirements.txt`, generado con `pip freeze` (mezcla directas e indirectas) | `pyproject.toml` (solo las directas) y `uv.lock` (versiones exactas de todas) |
| Reconstruir | `pip install -r requirements.txt` | `uv sync` |
| Velocidad | Más lento | Mucho más rápido (escrito en Rust) |
| Disponibilidad | `venv` y `pip` vienen con Python | Hay que instalar uv |

## Bitácora de uso de Copilot

| Fecha | Qué le pedí | Qué sugirió | Qué comprobé o cambié |
|---|---|---|---|
|  |  |  |  |
