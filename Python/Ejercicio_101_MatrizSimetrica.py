# Ejercicio 101 MatrizSimetrica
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

    simetrica = True

    # Comparar elementos con su transpuesta
    for i in range(m):
        for j in range(n):
            if A[i][j] != A[j][i]:
                simetrica = False

    # Mostrar resultado
    if simetrica:
        print("La matriz es simétrica")
    else:
        print("La matriz no es simétrica")
else:
    print("La matriz debe ser cuadrada")
