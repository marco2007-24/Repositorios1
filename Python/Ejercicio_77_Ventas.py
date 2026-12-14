# Ejercicio 77 Ventas
# Crear el arreglo para almacenar las ventas.
ventas = []

# Ingresar las ventas de los seis días.
for i in range(6):
    venta = float(input("Ingrese la venta: "))
    ventas.append(venta)

# Calcular el total y el promedio.
total = sum(ventas)
promedio = total / 6

# Identificar la venta mayor y menor.
mayor = max(ventas)
menor = min(ventas)

# Contar los días que superaron los 100 dólares.
sobre100 = sum(1 for v in ventas if v > 100)

# Calcular el porcentaje de días que superaron la meta.
porcentaje = sobre100 * 100 / 6

# Mostrar los resultados.
print("Total:", total)
print("Promedio:", promedio)
print("Mayor venta:", mayor, "Día:", ventas.index(mayor) + 1)
print("Menor venta:", menor, "Día:", ventas.index(menor) + 1)
print("Días sobre $100:", sobre100)
print("Porcentaje:", porcentaje, "%")
