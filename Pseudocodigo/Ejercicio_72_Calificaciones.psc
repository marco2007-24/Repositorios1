//Ejercicio 72 Calificaciones
Algoritmo Calificaciones
  Inicio
           // Definir variables y arreglo
          Definir notas, suma, promedio, mayor, menor Como Real
          Definir aprobados, reprobados, posMayor, posMenor, i Como Entero
          notas[12]
          suma <- 0
          aprobados <- 0
          reprobados <- 0
      
          // Ingresar y validar las 12 notas.
          Para i <- 1 Hasta 12 Hacer
              Repetir
                  Leer notas[i]
              Hasta Que notas[i] >= 0 Y notas[i] <= 10
      
              // Acumular las notas.
              suma <- suma + notas[i]
      
              // Contar aprobados y reprobados.
              Si notas[i] >= 7 Entonces
                  aprobados <- aprobados + 1
              Sino
                  reprobados <- reprobados + 1
              FinSi
      
              // Identificar la nota mayor y menor.
              Si i = 1 Entonces
                  mayor <- notas[i]
                  menor <- notas[i]
                  posMayor <- i
                  posMenor <- i
              Sino
                  Si notas[i] > mayor Entonces
                      mayor <- notas[i]
                      posMayor <- i
                  FinSi
                  Si notas[i] < menor Entonces
                      menor <- notas[i]
                      posMenor <- i
                  FinSi
              FinSi
          FinPara
      
          // Calcular el promedio.
          promedio <- suma / 12
      
          // Clasificar el rendimiento.
          Si promedio >= 9 Entonces
              nivel <- "Excelente"
          Sino
              Si promedio >= 7 Entonces
                  nivel <- "Bueno"
              Sino
                  Si promedio >= 5 Entonces
                      nivel <- "Regular"
                  Sino
                      nivel <- "Deficiente"
                  FinSi
              FinSi
          FinSi
      
          // Mostrar los resultados.
          Escribir "promedio, aprobados, reprobados"
          Escribir "mayor, posMayor, menor, posMenor"
          Escribir "nivel"
 Fin
