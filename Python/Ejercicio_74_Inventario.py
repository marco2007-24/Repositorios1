# Ejercicio 74 Inventario
# Crear el arreglo para almacenar el stock.
stock = []

# Ingresar y validar las cantidades.
for i in range(8):
    cantidad = int(input("Ingrese stock: "))
    while cantidad < 0:
        cantidad = int(input("El stock no puede ser negativo: "))
    stock.append(cantidad)

# Calcular el total y contar productos con stock bajo.
total = sum(stock)
bajo = sum(1 for x in stock if x < 5)

# Mostrar las estadísticas del inventario.
print("Stock total:", total)
print("Promedio:", total / 8)
print("Productos con stock bajo:", bajo)
print("Mayor stock:", max(stock), "Producto:", stock.index(max(stock)) + 1)
print("Menor stock:", min(stock), "Producto:", stock.index(min(stock)) + 1)

# Identificar los productos que necesitan reposición.
for i in range(8):
    if stock[i] < 5:
        print("Necesita reposición: producto", i + 1)
