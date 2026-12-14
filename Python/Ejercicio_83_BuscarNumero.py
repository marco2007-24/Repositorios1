#Ejercicio 83  BuscarNumero
# Crear el arreglo para almacenar los números.
numeros = []

# Ingresar los doce números.
for i in range(12):
    n = int(input("Ingrese número: "))
    numeros.append(n)

# Solicitar el número que se desea buscar.
buscado = int(input("Número a buscar: "))

# Inicializar el contador de apariciones.
contador = 0

# Recorrer el arreglo para encontrar coincidencias.
for i in range(12):
    if numeros[i] == buscado:
        contador += 1

        # Mostrar cada posición encontrada.
        print("Posición:", i + 1)

# Comprobar si existe y calcular el porcentaje.
if contador == 0:
    print("El número no existe")
else:
    porcentaje = contador * 100 / 12

    # Mostrar los resultados.
    print("Cantidad:", contador)
    print("Porcentaje:", porcentaje, "%")
