# Ejercicio 102 MultiplicarEscalar
# Leer dimensiones y escalar
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))
escalar = float(input("Ingrese escalar: "))

A = []
R = []

# Leer matriz
for i in range(m):
    fila = []
    for j in range(n):
        fila.append(float(input("Ingrese elemento: ")))
    A.append(fila)

# Multiplicar por el escalar
for i in range(m):
    fila = []
    for j in range(n):
        fila.append(A[i][j] * escalar)
    R.append(fila)

# Mostrar matriz resultante
print("Matriz resultante:")
for fila in R:
    print(fila)
