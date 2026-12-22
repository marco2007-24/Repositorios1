#Ejercicio 88 PromedioEstudianteMatrix
# Crear la matriz
Notas = [[0.0] * 6 for i in range(5)]

# Inicializar los acumuladores
suma1 = 0
suma2 = 0
suma3 = 0
suma4 = 0
suma5 = 0
SM = 0

print("Ingrese las notas")

for i in range(5):
    for j in range(6):
        aNotas[i][j] = float(input("Ingrese una nota: "))

        # Sumar las notas de cada estudiante
        if i == 0:
            suma1 = suma1 + aNotas[i][j]

        if i == 1:
            suma2 = suma2 + aNotas[i][j]

        if i == 2:
            suma3 = suma3 + aNotas[i][j]

        if i == 3:
            suma4 = suma4 + aNotas[i][j]

        if i == 4:
            suma5 = suma5 + aNotas[i][j]

        # Sumar todas las notas de la matriz
        SM = SM + aNotas[i][j]

# Calcular los promedios individuales
prom1 = suma1 / 6
prom2 = suma2 / 6
prom3 = suma3 / 6
prom4 = suma4 / 6
prom5 = suma5 / 6

# Calcular el promedio general
PM = SM / 30

# Mostrar los resultados
print("Promedio estudiante 1:", prom1)
print("Promedio estudiante 2:", prom2)
print("Promedio estudiante 3:", prom3)
print("Promedio estudiante 4:", prom4)
print("Promedio estudiante 5:", prom5)
print("Promedio de la matriz:", PM)
