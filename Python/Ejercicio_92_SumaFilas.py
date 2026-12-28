# Ejercicio 92 SumaFilas
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

A = []

# Leer matriz
for i in range(m):
    fila = []
    for j in range(n):
        fila.append(float(input("Ingrese elemento: ")))
    A.append(fila)

# Sumar cada fila
for i in range(m):
    suma = 0
    for j in range(n):
        suma += A[i][j]
    print("Suma de fila", i + 1, ":", suma)
