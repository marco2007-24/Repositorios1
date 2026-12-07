// Ejercicio 64 de Notas de un Grupo 

// Variables
suma = 0.0
total = 0
aprobados = 0
recuperacion = 0

//Entrada con centinela
nota = float(input("Ingrese nota (0-10, -1 para terminar): "))

while nota != -1:
    if 0 <= nota <= 10:
        suma += nota
        total += 1

        if nota >= 7:
            aprobados += 1
        elif nota >= 5:
            recuperacion += 1
    else:
        print("Nota inválida, ignorada")

    nota = float(input("Ingrese nota (0-10, -1 para terminar): "))

// Resultados
if total > 0:
    print(f"Promedio: {suma/total:.2f}")
    print(f"Total estudiantes: {total}")
    print(f"Aprobados: {aprobados}")
    print(f"Necesitan recuperación: {recuperacion}")
else:
    print("No se ingresaron notas válidas")
