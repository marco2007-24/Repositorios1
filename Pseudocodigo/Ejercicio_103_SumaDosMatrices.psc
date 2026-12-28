// Ejercicio 103 SumaDosMatrices
Algoritmo SumaDosMatrices
  Inicio
          // Leer dimensiones
          Escribir "Ingrese filas:"
          Leer m
          Escribir "Ingrese columnas:"
          Leer n
      
          Dimension A[m,n]
          Dimension B[m,n]
          Dimension R[m,n]
      
          // Leer primera matriz
          Escribir "Primera matriz:"
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Leer A[i,j]
              FinPara
          FinPara
      
          // Leer segunda matriz
          Escribir "Segunda matriz:"
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Leer B[i,j]
              FinPara
          FinPara
      
          // Sumar matrices
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  R[i,j] <- A[i,j] + B[i,j]
              FinPara
          FinPara
      
          // Mostrar resultado
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Escribir Sin Saltar R[i,j], " "
              FinPara
              Escribir ""
          FinPara
 Fin
