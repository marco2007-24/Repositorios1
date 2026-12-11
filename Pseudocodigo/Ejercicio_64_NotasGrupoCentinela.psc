// Problema 2: Procesamiento de Notas de un Grupo Centinela

Algoritmo NotasGrupoCentinela
  Inicio
         // Variables
         Definir nota, suma Como Real
         Definir total, aprobados, recuperacion Como Entero
         suma <- 0
         total <- 0
         aprobados <- 0
         recuperacion <- 0
         // Entrada con centinela
         Escribir "Ingrese nota (0-10, -1 para terminar): "
         Leer nota
         Mientras nota <> -1 Hacer
            Si nota >= 0 Y nota <= 10 Entonces
               suma <- suma + nota
               total <- total + 1
               Si nota >= 7 Entonces
                  aprobados <- aprobados + 1
               SiNo
                  Si nota >= 5 Entonces
                     recuperacion <- recuperacion + 1
                  FinSi
               FinSi
            SiNo
               Escribir "Nota inválida, ignorada"
            FinSi
            Escribir "Ingrese nota (0-10, -1 para terminar): "
            Leer nota
         FinMientras
         // Resultados
         Si total > 0 Entonces
            Escribir "Promedio: ", suma / total
            Escribir "Total estudiantes: ", total
            Escribir "Aprobados: ", aprobados
            Escribir "Necesitan recuperación: ", recuperacion
         SiNo
            Escribir "No se ingresaron notas válidas"
         FinSi
 Fin
