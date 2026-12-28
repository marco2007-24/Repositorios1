#Ejercicio 104 MultiplicacionMatrices
# Leer dimensiones de A y B
m = int(input("Filas de A: "))
n = int(input("Columnas de A: "))
p = int(input("Filas de B: "))
q = int(input("Columnas de B: "))

# Validar compatibilidad
if n == p:
    A = []
    B = []

    # Leer matriz A
    print("Primera matriz:")
    for i in range(m):
        fila = []
        for j in range(n):
            fila.append(float(input("Ingrese elemento: ")))
        A.append(fila)

    # Leer matriz B
    print("Segunda matriz:")
    for i in range(p):
        fila = []
        for j in range(q):
            fila.append(float(input("Ingrese elemento: ")))
        B.append(fila)

    # Crear matriz resultado
    R = [[0 for j in range(q)] for i in range(m)]

    # Multiplicar matrices
    for i in range(m):
        for j in range(q):
            for k in range(n):
                R[i][j] += A[i][k] * B[k][j]

    # Mostrar resultado
    print("Matriz resultante:")
    for fila in R:
        print(fila)
else:
    print("No se pueden multiplicar")
