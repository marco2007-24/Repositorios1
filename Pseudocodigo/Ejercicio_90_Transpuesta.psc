//Ejercicio 90 Transpuesta
Algoritmo Transpuesta
  Inicio
        // Leer las dimensiones
        Escribir "Ingrese filas:"
        Leer m
        Escribir "Ingrese columnas:"
        Leer n
    
         A[m,n]
         T[n,m]
    
        // Leer los elementos de la matriz
        Para (i <- 1 Hasta m) Hacer
            Para (j <- 1 Hasta n) Hacer
                Escribir "Ingrese elemento:"
                Leer A[i,j]
            FinPara
        FinPara
    
        // Intercambiar filas por columnas
        Para (i <- 1 Hasta m) Hacer
            Para (j <- 1 Hasta n) Hacer
                T[j,i] <- A[i,j]
            FinPara
        FinPara
    
        // Mostrar matriz original
        Escribir "Matriz original:"
        Para (i <- 1 Hasta m) Hacer
            Para (j <- 1 Hasta n) Hacer
                Escribir Sin Saltar A[i,j], " "
            FinPara
            Escribir ""
        FinPara
    
        // Mostrar matriz transpuesta
        Escribir "Matriz transpuesta:"
        Para (i <- 1 Hasta n) Hacer
            Para (j <- 1 Hasta m) Hacer
                Escribir Sin Saltar T[i,j], " "
            FinPara
            Escribir ""
        FinPara
 Fin
