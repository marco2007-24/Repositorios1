# Ejercicio 66 Generador de Números Primos y Suma de Serie

# Validación de entrada
while True:
    n = int(input("Ingrese límite N (>=2): "))
    if n >= 2:
        break
    print("Valor inválido")

# Asignar valores iniciales
cont_primos = 0
suma = 0

# Bucle para encontrar primos
for i in range(2, n+1):
    es_primo = True
    for j in range(2, i):
        if i % j == 0:
            es_primo = False
            break
    if es_primo:
        cont_primos += 1
    suma += i

# Presentar resultados
print(f"Cantidad de primos: {cont_primos}")
print(f"Suma de la serie 2 a N: {suma}")
