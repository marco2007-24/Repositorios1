# Ejercicio 75 Temperaturas
# Crear el arreglo de temperaturas.
temperaturas = []

# Ingresar las diez temperaturas.
for i in range(10):
    t = float(input("Ingrese temperatura: "))
    temperaturas.append(t)

# Calcular el promedio general.
promedio = sum(temperaturas) / 10

# Identificar la temperatura mayor y menor.
mayor = max(temperaturas)
menor = min(temperaturas)

# Contar los días con temperaturas superiores a 25.
sobre25 = sum(1 for t in temperaturas if t > 25)

# Clasificar el clima según el promedio.
if promedio > 25:
    clima = "Caluroso"
elif promedio >= 20:
    clima = "Templado"
else:
    clima = "Fresco"

# Mostrar los resultados.
print("Promedio:", promedio)
print("Temperatura mayor:", mayor, "Día:", temperaturas.index(mayor) + 1)
print("Temperatura menor:", menor, "Día:", temperaturas.index(menor) + 1)
print("Días sobre 25 grados:", sobre25)
print("Clima:", clima)
