// Ejercicio 102 MultiplicarEscalar
Algoritmo MultiplicarEscalar
  Inicio
        // Leer dimensiones
        Escribir "Ingrese filas:"
        Leer m
        Escribir "Ingrese columnas:"
        Leer n
    
        // Leer escalar
        Escribir "Ingrese escalar:"
        Leer escalar
    
        Dimension A[m,n]
        Dimension R[m,n]
    
        // Leer matriz
        Para i <- 1 Hasta m Hacer
            Para j <- 1 Hasta n Hacer
                Escribir "Ingrese elemento:"
                Leer A[i,j]
            FinPara
        FinPara
    
        // Multiplicar cada elemento
        Para i <- 1 Hasta m Hacer
            Para j <- 1 Hasta n Hacer
                R[i,j] <- A[i,j] * escalar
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
