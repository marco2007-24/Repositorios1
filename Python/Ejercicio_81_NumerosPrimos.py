#Ejercicio 81 NumerosPrimos
# Crear el arreglo para almacenar los números.
numeros = []

# Ingresar diez números enteros positivos.
for i in range(10):
    n = int(input("Ingrese número positivo: "))
    while n <= 0:
        n = int(input("Ingrese un número mayor que cero: "))
    numeros.append(n)

# Inicializar el contador y la suma de primos.
cantidad_primos = 0
suma_primos = 0

# Revisar cada número del arreglo.
for i in range(10):
    n = numeros[i]
    primo = True

    # Los números menores que 2 no son primos.
    if n < 2:
        primo = False
    else:
        # Comprobar si tiene divisores.
        for j in range(2, n):
            if n % j == 0:
                primo = False
                break

    # Contar y sumar los números primos.
    if primo:
        cantidad_primos += 1
        suma_primos += n
        print("Primo:", n, "Posición:", i + 1)

# Indicar si la mayoría son primos.
if cantidad_primos > 5:
    print("La mayoría son primos")
else:
    print("La mayoría no son primos")

# Mostrar la cantidad y suma de primos.
print("Cantidad de primos:", cantidad_primos)
print("Suma de primos:", suma_primos)
