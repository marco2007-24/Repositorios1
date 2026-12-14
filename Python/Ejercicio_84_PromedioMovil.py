#Ejercicio 84 PromedioMovil
# Crear el arreglo para almacenar las temperaturas.
temperaturas = []

# Ingresar las nueve temperaturas.
for i in range(9):
    t = float(input("Ingrese temperatura: "))
    temperaturas.append(t)

# Calcular el promedio general.
promedio_general = sum(temperaturas) / 9

# Inicializar las variables de análisis.
mayor = 0
cantidad_mayores = 0

# Calcular los promedios de tres días consecutivos.
for i in range(7):
    promedio_movil = (temperaturas[i] + temperaturas[i + 1] + temperaturas[i + 2]) / 3

    # Mostrar el promedio de cada grupo de días.
    print("Promedio de los días", i + 1, i + 2, i + 3, ":", promedio_movil)

    # Identificar el promedio móvil más alto.
    if i == 0 or promedio_movil > mayor:
        mayor = promedio_movil

    # Contar promedios superiores al promedio general.
    if promedio_movil > promedio_general:
        cantidad_mayores += 1

# Mostrar los resultados.
print("Promedio general:", promedio_general)
print("Promedio móvil mayor:", mayor)
print("Promedios superiores al general:", cantidad_mayores)
