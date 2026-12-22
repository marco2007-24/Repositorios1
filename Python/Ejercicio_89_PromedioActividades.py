#Ejercicio 89 PromedioActividades
# Crear la matriz
aNotas = [[0.0] * 6 for i in range(5)]

# Ingresar las notas
print("Ingrese las notas")

for i in range(5):
    for j in range(6):
        aNotas[i][j] = float(input("Ingrese una nota: "))

# Calcular el promedio de cada actividad
for j in range(6):
    suma = 0

    for i in range(5):
        suma = suma + aNotas[i][j]

    promedio = suma / 5

    # Mostrar el promedio de la actividad
    print("Actividad", j + 1, ":", promedio)
