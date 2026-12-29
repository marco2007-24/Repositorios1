#Ejercicio 105 IntercambiarFilas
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

# Leer filas que se intercambiarán
f1 = int(input("Ingrese primera fila: ")) - 1
f2 = int(input("Ingrese segunda fila: ")) - 1

# Intercambiar filas
A[f1], A[f2] = A[f2], A[f1]

# Mostrar matriz resultante
print("Matriz resultante:")
for fila in A:
    print(fila)
