# Ejercicio 107 ContarParesImpares
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

A = []
pares = 0
impares = 0

# Leer matriz y contar pares e impares
for i in range(m):
    fila = []
    for j in range(n):
        num = int(input("Ingrese número entero: "))
        fila.append(num)

        if num % 2 == 0:
            pares += 1
        else:
            impares += 1

    A.append(fila)

# Mostrar resultados
print("Cantidad de pares:", pares)
print("Cantidad de impares:", impares)
