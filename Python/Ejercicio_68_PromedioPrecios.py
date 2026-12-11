# Ejercicio 68 NotasEstudiantes
# Crear una lista para almacenar los precios
precios = []
suma = 0

# Ingresar la cantidad de productos
n = int(input("Cantidad de productos: "))

# Ingresar precios y acumular el total
for i in range(n):
    precio = float(input("Ingrese el precio: "))
    precios.append(precio)
    suma = suma + precio

# Calcular el promedio
promedio = suma / n

# Mostrar el total y el promedio
print("Total:", suma)
print("Promedio:", promedio)
