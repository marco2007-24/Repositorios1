# Ejercicio 108 MatrizIdentidad
# Leer orden de la matriz
n = int(input("Ingrese orden: "))

A = []

# Generar matriz identidad
for i in range(n):
    fila = []
    for j in range(n):
        if i == j:
            fila.append(1)
        else:
            fila.append(0)
    A.append(fila)

# Mostrar matriz identidad
print("Matriz identidad:")
for fila in A:
    print(fila)
