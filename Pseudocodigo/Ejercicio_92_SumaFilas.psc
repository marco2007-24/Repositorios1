//Ejercicio 92 SumaFilas
Algoritmo SumaFilas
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
    
        // Calcular suma de cada fila
        Para i <- 1 Hasta m Hacer
            suma <- 0
            Para j <- 1 Hasta n Hacer
                suma <- suma + A[i,j]
            FinPara
            Escribir "Suma de fila ", i, ": ", suma
        FinPara
 Fin
