// Ejercicio 74 Inventario
Algoritmo Inventario
  Inicio
           // Definir variables y arreglo
          Definir stock, total, promedio, mayor, menor Como Real
          Definir i, bajos, posMayor, posMenor Como Entero
          stock[8]
          total <- 0
          bajo <- 0
    
        // Ingresar y validar el stock de los productos.
        Para i <- 1 Hasta 8 Hacer
            Leer stock[i]
    
            Mientras stock[i] < 0 Hacer
                Leer stock[i]
            FinMientras
    
            // Acumular el stock total.
            total <- total + stock[i]
    
            // Contar productos con stock bajo.
            Si stock[i] < 5 Entonces
                bajo <- bajo + 1
            FinSi
    
            // Identificar el mayor y menor stock.
            Si i = 1 Entonces
                mayor <- stock[i]
                menor <- stock[i]
                posMayor <- i
                posMenor <- i
            Sino
                Si stock[i] > mayor Entonces
                    mayor <- stock[i]
                    posMayor <- i
                FinSi
                Si stock[i] < menor Entonces
                    menor <- stock[i]
                    posMenor <- i
                FinSi
            FinSi
        FinPara
    
        // Mostrar las estadísticas del inventario.
        Escribir "Total:", total
        Escribir "Promedio:", total / 8
        Escribir "Stock bajo:", bajo
        Escribir "Mayor:", mayor, posMayor
        Escribir "Menor:", menor, posMenor
    
        // Mostrar los productos que necesitan reposición.
        Para i <- 1 Hasta 8 Hacer
            Si stock[i] < 5 Entonces
                Escribir "Reponer producto:", i
            FinSi
        FinPara
Fin
