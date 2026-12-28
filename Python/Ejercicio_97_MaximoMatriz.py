# Ejercicio 97 MaximoMatriz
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

# Inicializar máximo
maximo = A[0][0]
fila_max = 0
col_max = 0

# Buscar el mayor elemento
for i in range(m):
    for j in range(n):
        if A[i][j] > maximo:
            maximo = A[i][j]
            fila_max = i
            col_max = j

# Mostrar resultado
print("Máximo:", maximo)
print("Fila:", fila_max + 1)
print("Columna:", col_max + 1)
