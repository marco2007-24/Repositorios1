#Ejericio 80 Descuentos
# Crear los arreglos de precios originales y finales.
precios = []
finales = []

# Inicializar los acumuladores y el contador.
total_original = 0
total_final = 0
descuentos = 0

# Ingresar los siete precios y aplicar descuentos.
for i in range(7):
    precio = float(input("Ingrese precio: "))
    precios.append(precio)

    # Acumular el total original.
    total_original += precio

    # Aplicar descuento si el precio supera 15 dólares.
    if precio > 15:
        final = precio * 0.90
        descuentos += 1
    else:
        final = precio

    # Guardar el precio final y acumularlo.
    finales.append(final)
    total_final += final

# Calcular el ahorro total.
ahorro = total_original - total_final

# Mostrar los precios originales y finales.
for i in range(7):
    print(precios[i], "->", finales[i])

# Mostrar los resultados generales.
print("Total original:", total_original)
print("Total final:", total_final)
print("Productos con descuento:", descuentos)
print("Ahorro:", ahorro)
