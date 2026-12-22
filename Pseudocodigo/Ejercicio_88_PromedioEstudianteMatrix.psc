//Ejercicio 88  PromedioEstudianteMatrix
Algoritmo PromedioEstudianteMatrix
          Inicio
              // Declarar la matriz
              Dimension aNotas[5][6] como real
          
              // Declarar las variables
              Definir i, j como entero
              Definir suma1, suma2, suma3, suma4, suma5, SM como real
              Definir prom1, prom2, prom3, prom4, prom5, PM como real
          
              // Inicializar los acumuladores
              suma1 = 0
              suma2 = 0
              suma3 = 0
              suma4 = 0
              suma5 = 0
              SM = 0
          
              Mostrar "Ingrese las notas"
          
              Para (i = 0; i < 5; i++) hacer
                  Para (j = 0; j < 6; j++) hacer
                      Leer aNotas[i][j]
          
                      // Sumar las notas de cada estudiante
                      Si (i == 0) entonces
                          suma1 = suma1 + aNotas[i][j]
                      FinSi
          
                      Si (i == 1) entonces
                          suma2 = suma2 + aNotas[i][j]
                      FinSi
          
                      Si (i == 2) entonces
                          suma3 = suma3 + aNotas[i][j]
                      FinSi
          
                      Si (i == 3) entonces
                          suma4 = suma4 + aNotas[i][j]
                      FinSi
          
                      Si (i == 4) entonces
                          suma5 = suma5 + aNotas[i][j]
                      FinSi
          
                      // Sumar todas las notas de la matriz
                      SM = SM + aNotas[i][j]
                  FinPara
              FinPara
          
              // Calcular el promedio de cada estudiante
              prom1 = suma1 / 6
              prom2 = suma2 / 6
              prom3 = suma3 / 6
              prom4 = suma4 / 6
              prom5 = suma5 / 6
          
              // Calcular el promedio general
              PM = SM / 30
          
              // Mostrar los resultados
              Mostrar "Promedio estudiante 1: ", prom1
              Mostrar "Promedio estudiante 2: ", prom2
              Mostrar "Promedio estudiante 3: ", prom3
              Mostrar "Promedio estudiante 4: ", prom4
              Mostrar "Promedio estudiante 5: ", prom5
              Mostrar "Promedio de la matriz: ", PM
          Fin
