// Ejercicio 108 MatrizIdentidad
Algoritmo MatrizIdentidad
    // Leer orden de la matriz
    Escribir "Ingrese orden:"
    Leer n

    Dimension A[n,n]

    // Generar matriz identidad
    Para i <- 1 Hasta n Hacer
        Para j <- 1 Hasta n Hacer
            Si (i = j) Entonces
                A[i,j] <- 1
            SiNo
                A[i,j] <- 0
            FinSi
        FinPara
    FinPara

    // Mostrar matriz identidad
    Para i <- 1 Hasta n Hacer
        Para j <- 1 Hasta n Hacer
            Escribir Sin Saltar A[i,j], " "
        FinPara
        Escribir ""
    FinPara
FinAlgoritmo
