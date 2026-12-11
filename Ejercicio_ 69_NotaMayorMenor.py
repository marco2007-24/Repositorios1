# Ejercicio 69 NotaMayorMenor
# Crear una lista para almacenar las notas
notas = []

# Ingresar las notas de los 5 estudiantes
for i in range(5):
    nota = float(input("Ingrese la nota: "))
    notas.append(nota)

# Inicializar la nota mayor y menor
mayor = notas[0]
menor = notas[0]

# Comparar las notas para encontrar la mayor y menor
for i in range(1, 5):
    if notas[i] > mayor:
        mayor = notas[i]

    if notas[i] < menor:
        menor = notas[i]

# Mostrar la nota más alta y la más baja
print("Nota más alta:", mayor)
print("Nota más baja:", menor)
