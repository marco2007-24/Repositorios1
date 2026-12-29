//Ejercicio 105 IntercambiarFilas
Algoritmo IntercambiarFilas
  Inicio
          // Leer dimensiones
          Escribir "Ingrese filas:"
          Leer m
          Escribir "Ingrese columnas:"
          Leer n
      
          A[m,n]
      
          // Leer matriz
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Leer A[i,j]
              FinPara
          FinPara
      
          // Leer filas que se intercambiarán
          Escribir "Ingrese primera fila:"
          Leer f1
          Escribir "Ingrese segunda fila:"
          Leer f2
      
          // Intercambiar elementos
          Para j <- 1 Hasta n Hacer
              aux <- A[f1,j]
              A[f1,j] <- A[f2,j]
              A[f2,j] <- aux
          FinPara
      
          // Mostrar matriz resultante
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Escribir Sin Saltar A[i,j], " "
              FinPara
              Escribir ""
          FinPara
 Fin
