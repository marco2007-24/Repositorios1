# Ejercicio 96 SumaDiagonal
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

if m == n:
    A = []
    suma = 0

    # Leer matriz
    for i in range(m):
        fila = []
        for j in range(n):
            fila.append(float(input("Ingrese elemento: ")))
        A.append(fila)

    # Sumar diagonal principal
    for i in range(m):
        suma += A[i][i]

    print("Suma diagonal:", suma)
else:
    print("La matriz debe ser cuadrada")
