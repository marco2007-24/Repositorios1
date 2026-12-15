// Ejercicio 80 Descuentos
Algoritmo Descuentos
  Inicio
          // Definir variables y arreglos
          Definir originales, finales, totalOriginal, totalFinal, ahorro Como Real
          Definir i, descuentos Como Entero
          precios[7]
          finales[7]
          totalOriginal <- 0
          totalFinal <- 0
          descuentos <- 0
      
          // Ingresar los siete precios originales.
          Para i <- 1 Hasta 7 Hacer
              Leer precios[i]
      
              // Acumular el total original.
              totalOriginal <- totalOriginal + precios[i]
      
              // Aplicar descuento del 10 % si supera 15 dólares.
              Si precios[i] > 15 Entonces
                  finales[i] <- precios[i] * 0.90
                  descuentos <- descuentos + 1
              Sino
                  finales[i] <- precios[i]
              FinSi
      
              // Acumular los precios finales.
              totalFinal <- totalFinal + finales[i]
          FinPara
      
          // Calcular el ahorro total.
          ahorro <- totalOriginal - totalFinal
      
          // Mostrar los precios originales y finales.
          Para i <- 1 Hasta 7 Hacer
              Escribir precios[i], finales[i]
          FinPara
      
          // Mostrar los resultados generales.
          Escribir totalOriginal, totalFinal
          Escribir descuentos, ahorro
 Fin
