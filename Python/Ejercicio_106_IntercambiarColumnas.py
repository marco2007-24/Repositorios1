#Ejercicio 106 IntercambiarColumnas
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

# Leer columnas que se intercambiarán
c1 = int(input("Ingrese primera columna: ")) - 1
c2 = int(input("Ingrese segunda columna: ")) - 1

# Intercambiar columnas
for i in range(m):
    A[i][c1], A[i][c2] = A[i][c2], A[i][c1]

# Mostrar matriz resultante
print("Matriz resultante:")
for fila in A:
    print(fila)
