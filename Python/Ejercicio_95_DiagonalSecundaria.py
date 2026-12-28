#Ejercicio 95 DiagonalSecundaria
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

if m == n:
    A = []

    # Leer matriz
    for i in range(m):
        fila = []
        for j in range(n):
            fila.append(float(input("Ingrese elemento: ")))
        A.append(fila)

    # Mostrar diagonal secundaria
    print("Diagonal secundaria:")
    for i in range(m):
        print(A[i][n - 1 - i])
else:
    print("La matriz debe ser cuadrada")
