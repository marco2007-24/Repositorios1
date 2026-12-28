//Ejercicio 97 MaximoMatriz
Algoritmo MaximoMatriz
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
    
        // Inicializar máximo
        maximo <- A[1,1]
        filaMax <- 1
        colMax <- 1
    
        // Buscar el mayor
        Para i <- 1 Hasta m Hacer
            Para j <- 1 Hasta n Hacer
                Si (A[i,j] > maximo) Entonces
                    maximo <- A[i,j]
                    filaMax <- i
                    colMax <- j
                FinSi
            FinPara
        FinPara
    
        // Mostrar máximo y posición
        Escribir "Máximo: ", maximo
        Escribir "Fila: ", filaMax
        Escribir "Columna: ", colMax
 Fin
