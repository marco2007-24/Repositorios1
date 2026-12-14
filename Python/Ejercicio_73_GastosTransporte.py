# Crear el arreglo de gastos.
gastos = []

# Ingresar y validar los siete gastos.
for i in range(7):
    gasto = float(input("Ingrese gasto diario: "))
    while gasto < 0:
        gasto = float(input("El gasto no puede ser negativo: "))
    gastos.append(gasto)

# Calcular el total y el promedio.
total = sum(gastos)
promedio = total / 7

# Identificar el mayor y menor gasto.
mayor = max(gastos)
menor = min(gastos)

# Contar los días que superaron el promedio.
sobre_promedio = sum(1 for g in gastos if g > promedio)

# Mostrar los resultados.
print("Total:", total)
print("Promedio:", promedio)
print("Mayor gasto:", mayor, "Día:", gastos.index(mayor) + 1)
print("Menor gasto:", menor, "Día:", gastos.index(menor) + 1)
print("Días sobre el promedio:", sobre_promedio)

# Mostrar recomendación de ahorro.
if total > 20:
    print("Se recomienda ahorrar")
