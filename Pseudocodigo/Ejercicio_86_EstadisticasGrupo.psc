// Ejercicio 86 EstadisticasGrupo
Algoritmo EstadisticasGrupo
  Inicio
           // Definir variables y arreglo
          Definir notas, suma, promedio, mayor, menor, rango Como Real
          Definir porcentaje Como Real
          Definir i, aprobados, reprobados Como Entero
          notas[10]
          suma <- 0
          aprobados <- 0
          reprobados <- 0
      
          // Ingresar y validar las diez notas.
          Para i <- 1 Hasta 10 Hacer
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
              Sino
                  Si notas[i] > mayor Entonces
                      mayor <- notas[i]
                  FinSi
                  Si notas[i] < menor Entonces
                      menor <- notas[i]
                  FinSi
              FinSi
          FinPara
      
          // Calcular el promedio, rango y porcentaje de aprobación.
          promedio <- suma / 10
          rango <- mayor - menor
          porcentaje <- aprobados * 100 / 10
      
          // Clasificar el rendimiento del grupo.
          Si porcentaje > 80 Entonces
              rendimiento <- "Alto"
          Sino
              Si porcentaje >= 50 Entonces
                  rendimiento <- "Medio"
              Sino
                  rendimiento <- "Bajo"
              FinSi
          FinSi
      
          // Mostrar el resumen estadístico.
          Escribir "Promedio:", promedio
          Escribir "Nota máxima:", mayor
          Escribir "Nota mínima:", menor
          Escribir "Rango:", rango
          Escribir "Aprobados:", aprobados
          Escribir "Reprobados:", reprobados
          Escribir "Porcentaje de aprobación:", porcentaje
          Escribir "Rendimiento:", rendimiento
   Fin
