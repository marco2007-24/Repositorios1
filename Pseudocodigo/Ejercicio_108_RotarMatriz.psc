// Ejercicio 108 RotarMatriz
Algoritmo RotarMatriz
   Inicio
        // Leer dimensiones
        Escribir "Ingrese filas:"
        Leer m
        Escribir "Ingrese columnas:"
        Leer n
    
        // Validar matriz cuadrada
        Si (m = n) Entonces
            Dimension A[m,n]
            Dimension R[m,n]
    
            // Leer matriz original
            Para i <- 1 Hasta m Hacer
                Para j <- 1 Hasta n Hacer
                    Escribir "Ingrese elemento:"
                    Leer A[i,j]
                FinPara
            FinPara
    
            // Rotar matriz 90 grados horario
            Para i <- 1 Hasta m Hacer
                Para j <- 1 Hasta n Hacer
                  R[j,n-i+1] <- A[i,j]
              FinPara
          FinPara
  
          // Mostrar matriz original
          Escribir "Matriz original:"
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Escribir Sin Saltar A[i,j], " "
              FinPara
              Escribir ""
          FinPara
  
          // Mostrar matriz rotada
          Escribir "Matriz rotada:"
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Escribir Sin Saltar R[i,j], " "
              FinPara
              Escribir ""
          FinPara
      SiNo
          Escribir "La matriz debe ser cuadrada"
      FinSi
 Fin
