//Ejercicio 96 SumaDiagonal
Algoritmo SumaDiagonal
  Inicio
        // Leer dimensiones
        Escribir "Ingrese filas:"
        Leer m
        Escribir "Ingrese columnas:"
        Leer n
    
        Si (m = n) Entonces
            Dimension A[m,n]
            suma <- 0
    
            // Leer matriz
            Para i <- 1 Hasta m Hacer
                Para j <- 1 Hasta n Hacer
                    Escribir "Ingrese elemento:"
                    Leer A[i,j]
                FinPara
            FinPara
    
            // Sumar diagonal principal
            Para i <- 1 Hasta m Hacer
                suma <- suma + A[i,i]
            FinPara
    
            // Mostrar suma
            Escribir "Suma diagonal: ", suma
        SiNo
            Escribir "La matriz debe ser cuadrada"
        FinSi
Fin
