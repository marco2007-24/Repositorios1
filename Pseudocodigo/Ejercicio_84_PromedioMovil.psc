// Ejercicio 84 PromedioMovil
Algoritmo PromedioMovil
  Inicio
           // Definir variables y arreglos
          Definir temperaturas, promedios, suma, promedioGeneral Como Real
          Definir mayor, promedioMovil Como Real
          Definir i, cantidad Como Entero
          temperaturas[9]
          suma <- 0
          cantidadMayores <- 0
      
          // Ingresar las nueve temperaturas.
          Para i <- 1 Hasta 9 Hacer
              Leer temperaturas[i]
      
              // Acumular las temperaturas.
              suma <- suma + temperaturas[i]
          FinPara
      
          // Calcular el promedio general.
          promedioGeneral <- suma / 9
      
          // Calcular los promedios de cada grupo de tres días.
          Para i <- 1 Hasta 7 Hacer
              promedioMovil <- (temperaturas[i] + temperaturas[i + 1] + temperaturas[i + 2]) / 3
      
              // Mostrar el promedio móvil de cada grupo.
              Escribir "Promedio de los días:", i, i + 1, i + 2
              Escribir promedioMovil
      
              // Identificar el promedio móvil más alto.
              Si i = 1 Entonces
                  mayor <- promedioMovil
              Sino
                  Si promedioMovil > mayor Entonces
                      mayor <- promedioMovil
                  FinSi
              FinSi
      
              // Contar promedios móviles superiores al promedio general.
              Si promedioMovil > promedioGeneral Entonces
                  cantidadMayores <- cantidadMayores + 1
              FinSi
          FinPara
      
          // Mostrar los resultados.
          Escribir "Promedio general:", promedioGeneral
          Escribir "Promedio móvil mayor:", mayor
          Escribir "Promedios superiores al general:", cantidadMayores
  Fin
