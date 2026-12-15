// Ejercicio 77 Ventas
Algoritmo Ventas
  Inicio
         // Definir variables y arreglo
        Definir ventas, total, promedio, mayor, menor, porcentaje Como Real
        Definir i, posMayor, posMenor, diasMeta Como Entero
        ventas[6]
        total <- 0
        sobre100 <- 0
    
        // Ingresar las ventas de los seis días.
        Para i <- 1 Hasta 6 Hacer
            Leer ventas[i]
            total <- total + ventas[i]
    
            // Identificar la venta mayor y menor.
            Si i = 1 Entonces
                mayor <- ventas[i]
                menor <- ventas[i]
                diaMayor <- i
                diaMenor <- i
            Sino
                Si ventas[i] > mayor Entonces
                    mayor <- ventas[i]
                    diaMayor <- i
                FinSi
                Si ventas[i] < menor Entonces
                    menor <- ventas[i]
                    diaMenor <- i
                FinSi
            FinSi
    
            // Contar los días que superaron los 100 dólares.
            Si ventas[i] > 100 Entonces
                sobre100 <- sobre100 + 1
            FinSi
        FinPara
    
        // Calcular el promedio y el porcentaje.
        promedio <- total / 6
        porcentaje <- sobre100 * 100 / 6
    
        // Mostrar los resultados.
        Escribir total, promedio
        Escribir mayor, diaMayor
        Escribir menor, diaMenor
        Escribir sobre100, porcentaje
 Fin
