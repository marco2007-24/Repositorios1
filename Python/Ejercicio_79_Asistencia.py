# Ejercicio 79 Asistencia
# Crear el arreglo de asistencias.
asistencias = []

# Ingresar y validar las diez asistencias.
for i in range(10):
    a = int(input("Ingrese asistencias (0 a 5): "))
    while a < 0 or a > 5:
        a = int(input("Ingrese un valor entre 0 y 5: "))
    asistencias.append(a)

# Calcular el promedio y porcentaje de asistencia.
promedio = sum(asistencias) / 10
porcentaje = promedio * 100 / 5

# Contar asistencia perfecta y más de dos faltas.
perfectas = sum(1 for a in asistencias if a == 5)
faltas = sum(1 for a in asistencias if a < 3)

# Identificar la mayor y menor asistencia.
mayor = max(asistencias)
menor = min(asistencias)

# Mostrar los resultados.
print("Promedio:", promedio)
print("Porcentaje:", porcentaje, "%")
print("Asistencia perfecta:", perfectas)
print("Faltaron más de dos días:", faltas)
print("Mayor asistencia:", mayor, "Estudiante:", asistencias.index(mayor) + 1)
print("Menor asistencia:", menor, "Estudiante:", asistencias.index(menor) + 1)

# Mostrar advertencia si el porcentaje es menor al 70 %.
if porcentaje < 70:
    print("Promedio de asistencia bajo")
