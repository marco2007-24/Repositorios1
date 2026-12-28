// Ejercicio 101 MatrizSimetrica
Algoritmo MatrizSimetrica
  Inicio
        // Leer dimensiones
        Escribir "Ingrese filas:"
        Leer m
        Escribir "Ingrese columnas:"
        Leer n
    
        Si (m = n) Entonces
            Dimension A[m,n]
            simetrica <- Verdadero
    
            // Leer matriz
            Para i <- 1 Hasta m Hacer
                Para j <- 1 Hasta n Hacer
                    Escribir "Ingrese elemento:"
                    Leer A[i,j]
                FinPara
            FinPara
    
            // Comparar elementos con su transpuesta
            Para i <- 1 Hasta m Hacer
                Para j <- 1 Hasta n Hacer
                    Si (A[i,j] <> A[j,i]) Entonces
                        simetrica <- Falso
                    FinSi
                FinPara
            FinPara
    
            // Mostrar resultado
            Si (simetrica = Verdadero) Entonces
                Escribir "La matriz es simétrica"
            SiNo
                Escribir "La matriz no es simétrica"
            FinSi
        SiNo
            Escribir "La matriz debe ser cuadrada"
        FinSi
 Fin
