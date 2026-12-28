#Ejercicio 91 SumaMatriz
# Leer dimensiones
m = int(input("Ingrese filas: "))
n = int(input("Ingrese columnas: "))

A = []
suma = 0

# Leer y sumar elementos
for i in range(m):
    fila = []
    for j in range(n):
        num = float(input("Ingrese elemento: "))
        fila.append(num)
        suma += num
    A.append(fila)

# Mostrar resultado
print("La suma total es:", suma)
