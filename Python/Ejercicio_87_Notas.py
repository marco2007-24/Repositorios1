#Ejercicio 87 Notas
# Crear la matriz de 5 filas y 6 columnas
aNotas = [[0.0] * 6 for i in range(5)]

# Ingresar las notas
print("Ingrese las notas")

for i in range(5):
    for j in range(6):
        aNotas[i][j] = float(input("Ingrese una nota: "))

# Mostrar las notas ingresadas
print("Notas de los estudiantes")

for i in range(5):
    for j in range(6):
        print(aNotas[i][j], end=" ")
    print()
