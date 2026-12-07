#  Ejercicio Menú de Caja de Comercio Local 

# Variables
total = 0.0

# Menú 
while True:
    print("1. Registrar venta  2. Aplicar descuento  3. Ver total  4. Salir")
    opcion = int(input("Opción: "))

    # Registrar venta
    if opcion == 1:
        monto = float(input("Monto de la venta: "))
        total += monto

    # Aplicar descuento
    elif opcion == 2:
        descuento = float(input("Porcentaje de descuento: "))
        total -= total * descuento / 100

    # Ver total
    elif opcion == 3:
        print(f"Total actual: ${total:.2f}")

    # Salir
    elif opcion == 4:
        break
    else:
        print("Opción inválida")

# Presentar resultado final
print(f"Total final del día: ${total:.2f}")
