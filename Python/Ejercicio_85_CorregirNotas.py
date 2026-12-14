# Ejercicio 85 CorregirNotas
# Crear el arreglo para almacenar las notas.
notas = []

# Ingresar las diez notas sin validación inicial.
for i in range(10):
    nota = float(input("Ingrese nota: "))
    notas.append(nota)

# Contar las notas que están fuera del rango.
invalidas = sum(1 for n in notas if n < 0 or n > 10)
correcciones = 0

# Solicitar corrección solamente de las notas inválidas.
for i in range(10):
    if notas[i] < 0 or notas[i] > 10:
        nueva = float(input("Corrija la nota: "))

        # Repetir hasta que la nota esté dentro del rango.
        while nueva < 0 or nueva > 10:
            nueva = float(input("Ingrese una nota entre 0 y 10: "))

        # Guardar la nota corregida.
        notas[i] = nueva
        correcciones += 1

# Calcular el promedio final.
promedio = sum(notas) / 10

# Mostrar los resultados.
print("Notas inválidas:", invalidas)
print("Correcciones realizadas:", correcciones)
print("Promedio final:", promedio)
