# Ejercicio 71 InvertirNombres
# Crear una lista para almacenar los nombres
nombres = []

# Ingresar la cantidad de estudiantes
n = int(input("Cantidad de estudiantes: "))

# Ingresar los nombres de los estudiantes
for i in range(n):
    nombre = input("Ingrese el nombre: ")
    nombres.append(nombre)

# Mostrar los nombres en orden inverso
print("Nombres en orden inverso:")

for i in range(n - 1, -1, -1):
    print(nombres[i])
