# Ejercicio 93 SumaColumnas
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

# Sumar cada columna
for j in range(n):
    suma = 0
    for i in range(m):
        suma += A[i][j]
    print("Suma de columna", j + 1, ":", suma)
