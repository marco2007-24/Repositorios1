#Ejercicio 94 DiagonalPrincipal 
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

# Validar matriz cuadrada
if m == n:
    A = []

    # Leer matriz
    for i in range(m):
        fila = []
        for j in range(n):
            fila.append(float(input("Ingrese elemento: ")))
        A.append(fila)

    # Mostrar diagonal principal
    print("Diagonal principal:")
    for i in range(m):
        print(A[i][i])
else:
    print("La matriz debe ser cuadrada")
