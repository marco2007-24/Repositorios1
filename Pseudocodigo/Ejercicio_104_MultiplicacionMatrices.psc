//Ejercicio 104 MultiplicacionMatrices
Algoritmo MultiplicacionMatrices
  Inicio
          // Leer dimensiones de la primera matriz
          Escribir "Filas de A:"
          Leer m
          Escribir "Columnas de A:"
          Leer n
      
          // Leer dimensiones de la segunda matriz
          Escribir "Filas de B:"
          Leer p
          Escribir "Columnas de B:"
          Leer q
      
          // Validar compatibilidad
          Si (n = p) Entonces
              Dimension A[m,n]
              Dimension B[p,q]
              Dimension R[m,q]
      
              // Leer matriz A
              Para i <- 1 Hasta m Hacer
                  Para j <- 1 Hasta n Hacer
                      Leer A[i,j]
                  FinPara
              FinPara
      
              // Leer matriz B
              Para i <- 1 Hasta p Hacer
                  Para j <- 1 Hasta q Hacer
                      Leer B[i,j]
                  FinPara
              FinPara
      
              // Multiplicar matrices
              Para i <- 1 Hasta m Hacer
                  Para j <- 1 Hasta q Hacer
                      R[i,j] <- 0
                      Para k <- 1 Hasta n Hacer
                          R[i,j] <- R[i,j] + A[i,k] * B[k,j]
                      FinPara
                  FinPara
              FinPara
      
              // Mostrar resultado
              Para i <- 1 Hasta m Hacer
                  Para j <- 1 Hasta q Hacer
                      Escribir Sin Saltar R[i,j], " "
                  FinPara
                  Escribir ""
              FinPara
          SiNo
              Escribir "No se pueden multiplicar"
          FinSi
 Fin
