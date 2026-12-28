// Ejercicio 99 ContarMayores
Algoritmo ContarMayores
  Inicio
        // Leer dimensiones
        Escribir "Ingrese filas:"
        Leer m
        Escribir "Ingrese columnas:"
        Leer n
    
        // Leer valor de referencia
        Escribir "Ingrese valor de referencia:"
        Leer referencia
    
        Dimension A[m,n]
        contador <- 0
    
        // Leer matriz y contar mayores
        Para i <- 1 Hasta m Hacer
            Para j <- 1 Hasta n Hacer
                Escribir "Ingrese elemento:"
                Leer A[i,j]
    
                Si (A[i,j] > referencia) Entonces
                    contador <- contador + 1
                FinSi
            FinPara
        FinPara
    
        // Mostrar cantidad
        Escribir "Cantidad de elementos mayores: ", contador
  Fin
