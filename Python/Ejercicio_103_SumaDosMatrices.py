#Ejercicio 103 SumaDosMatrices
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

A = []
B = []
R = []

# Leer primera matriz
print("Primera matriz:")
for i in range(m):
    fila = []
    for j in range(n):
        fila.append(float(input("Ingrese elemento: ")))
    A.append(fila)

# Leer segunda matriz
print("Segunda matriz:")
for i in range(m):
    fila = []
    for j in range(n):
        fila.append(float(input("Ingrese elemento: ")))
    B.append(fila)

# Sumar matrices
for i in range(m):
    fila = []
    for j in range(n):
        fila.append(A[i][j] + B[i][j])
    R.append(fila)

# Mostrar resultado
print("Matriz resultante:")
for fila in R:
    print(fila)
