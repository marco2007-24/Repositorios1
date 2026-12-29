# Ejercicio 109 RotarMatriz
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

if m == n:
    A = []
    R = [[0 for j in range(n)] for i in range(m)]

    # Leer matriz original
    for i in range(m):
        fila = []
        for j in range(n):
            fila.append(float(input("Ingrese elemento: ")))
        A.append(fila)

    # Rotar matriz 90 grados horario
    for i in range(m):
        for j in range(n):
            R[j][n - 1 - i] = A[i][j]

    # Mostrar matriz original
    print("Matriz original:")
    for fila in A:
        print(fila)

    # Mostrar matriz rotada
    print("Matriz rotada:")
    for fila in R:
        print(fila)
else:
    print("La matriz debe ser cuadrada")
