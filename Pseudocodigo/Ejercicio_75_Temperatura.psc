// Ejercicio 75 Temperatura
Algoritmo Temperaturas
  Inicio
        // Definir variables y arreglo
        Definir temperaturas, suma, promedio, mayor, menor Como Real
        Definir i, posMayor, posMenor, dias Como Entero
        temperaturas[10]
        suma <- 0
    
        // Ingresar las diez temperaturas.
        Para i <- 1 Hasta 10 Hacer
            Leer temperaturas[i]
    
            // Acumular las temperaturas.
            suma <- suma + temperaturas[i]
    
            // Identificar la temperatura mayor y menor.
            Si i = 1 Entonces
                mayor <- temperaturas[i]
                menor <- temperaturas[i]
                diaMayor <- i
                diaMenor <- i
            Sino
                Si temperaturas[i] > mayor Entonces
                    mayor <- temperaturas[i]
                    diaMayor <- i
                FinSi
                Si temperaturas[i] < menor Entonces
                    menor <- temperaturas[i]
                    diaMenor <- i
                FinSi
            FinSi
        FinPara
    
        // Calcular el promedio.
        promedio <- suma / 10
        sobre25 <- 0
    
        // Contar temperaturas superiores a 25 grados.
        Para i <- 1 Hasta 10 Hacer
            Si temperaturas[i] > 25 Entonces
                sobre25 <- sobre25 + 1
            FinSi
        FinPara
    
        // Clasificar el clima del período.
        Si promedio > 25 Entonces
            clima <- "Caluroso"
        Sino
            Si promedio >= 20 Entonces
                clima <- "Templado"
            Sino
                clima <- "Fresco"
            FinSi
        FinSi
    
        // Mostrar los resultados.
        Escribir promedio, mayor, diaMayor
        Escribir menor, diaMenor, sobre25, clima
 Fin
