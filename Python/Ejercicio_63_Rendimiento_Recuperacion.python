# Ejercicio 63  Clasificación de Rendimiento con Recuperación

# Solicitar los valores de entrada
nota = float(input("Ingrese la nota final (0-10): "))
asistencia = float(input("Ingrese la asistencia (%): "))
recuperacion = input("¿Realizó recuperación? (S/N): ").upper()

# Comprobar que las entradas sean válidas
if nota < 0 or nota > 10 or asistencia < 0 or asistencia > 100 or recuperacion not in ("S", "N"):
    print("Datos inválidos")

else:
    # Preparar clasificación
    clasificacion = ""

    # Comprobar rendimiento excelente
    if nota >= 9 and asistencia >= 90:
        clasificacion = "Excelente"

    # Comprobar rendimiento bueno
    elif nota >= 7 and asistencia >= 80:
        clasificacion = "Bueno"

    # Comprobar rendimiento regular
    elif nota >= 6 and asistencia >= 70:
        clasificacion = "Regular"

    # Comprobar aprobación con recuperación
    elif recuperacion == "S" and nota >= 5:
        clasificacion = "Aprobado con recuperación"

    # Clasificar como reprobado
    else:
        clasificacion = "Reprobado"

    # Presentar el resultado calculado
    print("Clasificación:", clasificacion)

    if clasificacion == "Reprobado":
        print("Se recomienda reforzar los contenidos.")
    else:
        print("¡Buen trabajo! Continúa así.")
