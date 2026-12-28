# Ejercicio 99 ContarMayores
# Leer dimensiones y referencia
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))
referencia = float(input("Ingrese valor de referencia: "))

A = []
contador = 0

# Leer matriz y contar elementos mayores
for i in range(m):
    fila = []
    for j in range(n):
        num = float(input("Ingrese elemento: "))
        fila.append(num)

        if num > referencia:
            contador += 1

    A.append(fila)

# Mostrar cantidad
print("Cantidad de elementos mayores:", contador)
