# Ejercicio 98 MinimoMatriz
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

# Inicializar mínimo
minimo = A[0][0]
fila_min = 0
col_min = 0

# Buscar el menor
for i in range(m):
    for j in range(n):
        if A[i][j] < minimo:
            minimo = A[i][j]
            fila_min = i
            col_min = j

# Mostrar resultado
print("Mínimo:", minimo)
print("Fila:", fila_min + 1)
print("Columna:", col_min + 1)
