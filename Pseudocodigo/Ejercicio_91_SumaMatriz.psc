//Ejercicio 91 SumaMatriz
Algoritmo SumaMatriz
  Inicio
        // Leer dimensiones
        Escribir "Ingrese filas:"
        Leer m
        Escribir "Ingrese columnas:"
        Leer n
    
        Dimension A[m,n]
        suma <- 0
    
        // Leer y sumar los elementos
        Para i <- 1 Hasta m Hacer
            Para j <- 1 Hasta n Hacer
                Escribir "Ingrese elemento:"
                Leer A[i,j]
                suma <- suma + A[i,j]
            FinPara
        FinPara
    
        // Mostrar suma total
        Escribir "La suma es: ", suma
 Fin
