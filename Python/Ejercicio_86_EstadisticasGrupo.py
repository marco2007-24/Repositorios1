#Ejercicio 86  EstadisticasGrupo
# Crear el arreglo para almacenar las notas.
notas = []

# Ingresar y validar las diez notas.
for i in range(10):
    nota = float(input("Ingrese nota: "))

    while nota < 0 or nota > 10:
        nota = float(input("Ingrese una nota entre 0 y 10: "))

    notas.append(nota)

# Calcular el promedio.
promedio = sum(notas) / 10

# Identificar la nota máxima y mínima.
mayor = max(notas)
menor = min(notas)

# Calcular el rango.
rango = mayor - menor

# Contar aprobados y reprobados.
aprobados = sum(1 for n in notas if n >= 7)
reprobados = 10 - aprobados

# Calcular el porcentaje de aprobación.
porcentaje = aprobados * 100 / 10

# Clasificar el rendimiento del grupo.
if porcentaje > 80:
    rendimiento = "Alto"
elif porcentaje >= 50:
    rendimiento = "Medio"
else:
    rendimiento = "Bajo"

# Mostrar el resumen estadístico.
print("Promedio:", promedio)
print("Nota máxima:", mayor)
print("Nota mínima:", menor)
print("Rango:", rango)
print("Aprobados:", aprobados)
print("Reprobados:", reprobados)
print("Porcentaje de aprobación:", porcentaje, "%")
print("Rendimiento:", rendimiento)
