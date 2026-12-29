//Ejercicio 106 IntercambiarColumnas
Algoritmo IntercambiarColumnas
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
    
        // Leer columnas que se intercambiarán
        Escribir "Ingrese primera columna:"
        Leer c1
        Escribir "Ingrese segunda columna:"
        Leer c2
    
        // Intercambiar columnas
        Para i <- 1 Hasta m Hacer
            aux <- A[i,c1]
            A[i,c1] <- A[i,c2]
            A[i,c2] <- aux
        FinPara
    
        // Mostrar matriz resultante
        Para i <- 1 Hasta m Hacer
            Para j <- 1 Hasta n Hacer
                Escribir Sin Saltar A[i,j], " "
            FinPara
            Escribir ""
        FinPara
 Fin
