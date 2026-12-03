usuarios_por_departamento = {}

with open('datos/usuarios.txt', 'r', encoding='utf-8') as archivo:
    for linea in archivo:
        nombre, departamento = linea.strip().split(';')
        usuarios_por_departamento[departamento] = usuarios_por_departamento.get(departamento, 0) + 1

for departamento, cantidad in usuarios_por_departamento.items():
    print(f'{departamento}: {cantidad}')
