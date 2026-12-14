#Ejercicio 72 Calificaciones.pcs
# Crear el arreglo de notas.
notas = []

# Ingresar y validar las 12 notas.
for i in range(12):
    nota = float(input("Ingrese nota: "))
    while nota < 0 or nota > 10:
        nota = float(input("Ingrese una nota entre 0 y 10: "))
    notas.append(nota)

# Calcular el promedio y contar aprobados y reprobados.
promedio = sum(notas) / 12
aprobados = sum(1 for n in notas if n >= 7)
reprobados = 12 - aprobados

# Identificar la nota mayor y menor y sus posiciones.
mayor = max(notas)
menor = min(notas)
pos_mayor = notas.index(mayor) + 1
pos_menor = notas.index(menor) + 1

# Clasificar el rendimiento del paralelo.
if promedio >= 9:
    nivel = "Excelente"
elif promedio >= 7:
    nivel = "Bueno"
elif promedio >= 5:
    nivel = "Regular"
else:
    nivel = "Deficiente"

# Mostrar los resultados.
print("Promedio:", promedio)
print("Aprobados:", aprobados)
print("Reprobados:", reprobados)
print("Nota mayor:", mayor, "Posición:", pos_mayor)
print("Nota menor:", menor, "Posición:", pos_menor)
print("Nivel:", nivel)
