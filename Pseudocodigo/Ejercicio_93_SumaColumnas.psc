//Ejercicio 93 SumaColumnas
Algoritmo SumaColumnas
  Inicio
          // Leer dimensiones
            Escribir "Ingrese filas:"
            Leer m
            Escribir "Ingrese columnas:"
            Leer n
        
            Dimension A[m,n]
        
            // Leer matriz
            Para i <- 1 Hasta m Hacer
                Para j <- 1 Hasta n Hacer
                    Escribir "Ingrese elemento:"
                    Leer A[i,j]
                FinPara
            FinPara
        
            // Sumar cada columna
            Para j <- 1 Hasta n Hacer
                suma <- 0
                Para i <- 1 Hasta m Hacer
                    suma <- suma + A[i,j]
                FinPara
                Escribir "Suma de columna ", j, ": ", suma
            FinPara
 Fin
