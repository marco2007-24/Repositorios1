# Ejericio 82 OrdenarNotas
# Crear el arreglo para almacenar las notas.
notas = []

# Ingresar las ocho notas.
for i in range(8):
    nota = float(input("Ingrese nota: "))
    notas.append(nota)

# Ordenar las notas de menor a mayor.
for i in range(7):
    for j in range(7 - i):
        if notas[j] > notas[j + 1]:
            notas[j], notas[j + 1] = notas[j + 1], notas[j]

# Calcular la mediana con las dos notas centrales.
mediana = (notas[3] + notas[4]) / 2

# Calcular la diferencia entre la nota mayor y menor.
diferencia = notas[7] - notas[0]

# Mostrar los resultados.
print("Notas ordenadas:", notas)
print("Mediana:", mediana)
print("Nota menor:", notas[0])
print("Nota mayor:", notas[7])
print("Diferencia:", diferencia)
