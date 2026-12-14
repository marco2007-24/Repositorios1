// Ejercicio 78 Edades
# Crear el arreglo de edades.
edades = []

# Ingresar y validar las veinte edades.
for i in range(20):
    edad = int(input("Ingrese edad: "))
    while edad < 15 or edad > 40:
        edad = int(input("Ingrese una edad entre 15 y 40: "))
    edades.append(edad)

# Calcular el promedio.
promedio = sum(edades) / 20

# Contar las edades por rangos.
menores = sum(1 for e in edades if e < 18)
entre = sum(1 for e in edades if 18 <= e <= 25)
mayores = sum(1 for e in edades if e > 25)

# Encontrar la edad que más se repite.
frecuencias = {}
for edad in edades:
    frecuencias[edad] = frecuencias.get(edad, 0) + 1

moda = max(frecuencias, key=frecuencias.get)

# Mostrar los resultados.
print("Promedio:", promedio)
print("Menores de 18:", menores)
print("Entre 18 y 25:", entre)
print("Mayores de 25:", mayores)
print("Edad más frecuente:", moda)
