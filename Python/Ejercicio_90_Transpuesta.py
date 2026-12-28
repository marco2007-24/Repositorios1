# Ejercicio 90 Transpuesta
# Leer las dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

# Crear la matriz
A = []

# Leer los elementos
for i in range(m):
    fila = []
    for j in range(n):
        valor = float(input("Ingrese elemento: "))
        fila.append(valor)
    A.append(fila)

# Crear la matriz transpuesta
T = []
for j in range(n):
    fila = []
    for i in range(m):
        fila.append(A[i][j])
    T.append(fila)

# Mostrar la matriz original
print("Matriz original:")
for fila in A:
    print(fila)

# Mostrar la matriz transpuesta
print("Matriz transpuesta:")
for fila in T:
    print(fila)
