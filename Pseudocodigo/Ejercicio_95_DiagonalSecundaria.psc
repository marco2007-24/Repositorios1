//Ejercicio 95 DiagonalSecundaria
Algoritmo DiagonalSecundaria
   Inicio
          // Leer dimensiones
          Escribir "Ingrese filas:"
          Leer m
          Escribir "Ingrese columnas:"
          Leer n
      
          // Validar matriz cuadrada
          Si (m = n) Entonces
              Dimension A[m,n]
      
              // Leer matriz
              Para i <- 1 Hasta m Hacer
                  Para j <- 1 Hasta n Hacer
                      Escribir "Ingrese elemento:"
                      Leer A[i,j]
                  FinPara
              FinPara
      
              // Mostrar diagonal secundaria
              Para i <- 1 Hasta m Hacer
                  Escribir A[i,n-i+1]
              FinPara
          SiNo
              Escribir "La matriz debe ser cuadrada"
          FinSi
 Fin
