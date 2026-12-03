nombre = input('Nombre: ').strip()
departamento = input('Departamento: ').strip()

# El ';' separa los campos, así que no puede ir dentro de ellos
if not nombre or not departamento or ';' in nombre + departamento:
    print('Datos no válidos: no pueden estar vacíos ni contener ";"')
else:
    with open('datos/usuarios.txt', 'a', encoding='utf-8') as archivo:
        archivo.write(f'{nombre};{departamento}\n')
    print('Usuario guardado correctamente')
