// Ejercicio 100 PromedioMatriz
Algoritmo PromedioMatriz
  Inicio
          // Leer dimensiones
          Escribir "Ingrese filas:"
          Leer m
          Escribir "Ingrese columnas:"
          Leer n
      
          Dimension A[m,n]
          suma <- 0
      
          // Leer y sumar elementos
          Para i <- 1 Hasta m Hacer
              Para j <- 1 Hasta n Hacer
                  Escribir "Ingrese elemento:"
                  Leer A[i,j]
                  suma <- suma + A[i,j]
              FinPara
          FinPara
      
          // Calcular promedio
          promedio <- suma / (m*n)
      
          // Mostrar promedio con dos decimales
          Escribir "Promedio: ", Redon(promedio*100)/100
 Fin
