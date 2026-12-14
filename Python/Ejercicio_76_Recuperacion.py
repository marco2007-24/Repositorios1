# Ejercicio 76 Recuperacion
# Crear el arreglo para almacenar las notas.
notas = []

# Ingresar y validar las quince notas.
for i in range(15):
    nota = float(input("Ingrese nota: "))
    while nota < 0 or nota > 10:
        nota = float(input("Ingrese una nota entre 0 y 10: "))
    notas.append(nota)

# Calcular el promedio inicial.
promedio_inicial = sum(notas) / 15
recuperan = 0

# Identificar y actualizar las notas de recuperación.
for i in range(15):
    if notas[i] < 7:
        recuperan += 1

        # Ingresar y validar la nueva nota.
        nueva = float(input("Ingrese nueva nota: "))
        while nueva < 0 or nueva > 10:
            nueva = float(input("Ingrese una nota entre 0 y 10: "))

        # Reemplazar solamente si la nueva nota es mayor.
        if nueva > notas[i]:
            notas[i] = nueva

# Contar los aprobados después de la recuperación.
aprobados = sum(1 for n in notas if n >= 7)

# Mostrar los resultados finales.
print("Promedio inicial:", promedio_inicial)
print("Deben recuperación:", recuperan)
print("Promedio final:", sum(notas) / 15)
print("Aprobados finales:", aprobados)
