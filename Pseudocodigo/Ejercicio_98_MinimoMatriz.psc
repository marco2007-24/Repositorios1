//Ejercicio 98 MinimoMatriz
Algoritmo MinimoMatriz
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
    
        // Inicializar mínimo
        minimo <- A[1,1]
        filaMin <- 1
        colMin <- 1
    
        // Buscar el menor
        Para i <- 1 Hasta m Hacer
            Para j <- 1 Hasta n Hacer
                Si (A[i,j] < minimo) Entonces
                    minimo <- A[i,j]
                    filaMin <- i
                    colMin <- j
                FinSi
            FinPara
        FinPara
    
        // Mostrar mínimo y posición
        Escribir "Mínimo: ", minimo
        Escribir "Fila: ", filaMin
        Escribir "Columna: ", colMin
 Fin
