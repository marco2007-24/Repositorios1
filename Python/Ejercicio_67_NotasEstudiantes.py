# Ejercicio 67 NotasEstudiantes
# Crear una lista para almacenar las notas
notas = []

# Ingresar las notas de los 6 estudiantes
for i in range(6):
    nota = float(input("Ingrese la nota: "))
    notas.append(nota)

# Verificar quién aprobó y quién reprobó
for i in range(6):
    if notas[i] >= 7:
        print("Estudiante", i + 1, "aprobó")
    else:
        print("Estudiante", i + 1, "reprobó")
