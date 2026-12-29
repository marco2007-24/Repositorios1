// Ejercicio 107 ContarParesImpares
Algoritmo ContarParesImpares
  Inicio
          // Leer dimensiones
          Escribir "Ingrese filas:"
          Leer m
          Escribir "Ingrese columnas:"
          Leer n
      
          Dimension A[m,n]
          pares <- 0
          impares <- 0
      
          // Leer matriz y contar pares e impares
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Escribir "Ingrese número entero:"
                  Leer A[i,j]
      
                  Si (A[i,j] MOD 2 = 0) Entonces
                      pares <- pares + 1
                  SiNo
                      impares <- impares + 1
                  FinSi
              FinPara
          FinPara
      
          // Mostrar resultados
          Escribir "Cantidad de pares: ", pares
          Escribir "Cantidad de impares: ", impares
  Fin
