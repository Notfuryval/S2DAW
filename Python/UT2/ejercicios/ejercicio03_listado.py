total = 0

with open('datos/usuarios.txt', 'r', encoding='utf-8') as archivo:
    for linea in archivo:
        total += 1
        print(f"{total}. {linea.strip().replace(';', ' - ')}")

print(f'Total de usuarios: {total}')
