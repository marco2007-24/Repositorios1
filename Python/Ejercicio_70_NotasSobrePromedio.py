# Ejercicio 70 NotasSobrePromedio
# Crear una lista y las variables necesarias
notas = []
suma = 0
contador = 0

# Ingresar la cantidad de estudiantes
n = int(input("Cantidad de estudiantes: "))

# Ingresar las notas y acumular la suma
for i in range(n):
    nota = float(input("Ingrese la nota: "))
    notas.append(nota)
    suma = suma + nota

# Calcular el promedio del grupo
promedio = suma / n

# Contar las notas que superan el promedio
for i in range(n):
    if notas[i] > promedio:
        contador = contador + 1

# Mostrar el promedio y la cantidad de notas superiores
print("Promedio:", promedio)
print("Notas por encima del promedio:", contador)
