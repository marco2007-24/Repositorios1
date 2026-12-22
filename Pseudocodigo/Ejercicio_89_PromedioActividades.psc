//Ejercicio 89 PromedioActividades
Algoritmo PromedioActividades
  Inicio
            // Declarar la matriz
            Dimension aNotas[5][6] como real
        
            // Declarar las variables
            Definir i, j como entero
            Definir suma, promedio como real
        
            // Ingresar las notas
            Mostrar "Ingrese las notas"
        
            Para (i = 0; i < 5; i++) hacer
                Para (j = 0; j < 6; j++) hacer
                    Leer aNotas[i][j]
                FinPara
            FinPara
        
            // Calcular el promedio de cada actividad
            Para (j = 0; j < 6; j++) hacer
                suma = 0
        
                Para (i = 0; i < 5; i++) hacer
                    suma = suma + aNotas[i][j]
                FinPara
        
                promedio = suma / 5
        
                // Mostrar el promedio de la actividad
                Mostrar "Actividad ", j + 1, ": ", promedio
            FinPara
  Fin
