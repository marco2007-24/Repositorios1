// Ejercicio 82 OrdenarNotas
Algoritmo OrdenarNotas
   Inicio
           // Definir variables y arreglo
          Definir notas, aux, mediana, diferencia Como Real
          Definir i, j Como Entero
          notas[8]
      
          // Ingresar las ocho notas.
          Para i <- 1 Hasta 8 Hacer
              Leer notas[i]
          FinPara
      
          // Ordenar las notas de menor a mayor usando burbuja.
          Para i <- 1 Hasta 7 Hacer
              Para j <- 1 Hasta 8 - i Hacer
                  Si notas[j] > notas[j + 1] Entonces
                      aux <- notas[j]
                      notas[j] <- notas[j + 1]
                      notas[j + 1] <- aux
                  FinSi
              FinPara
          FinPara
      
          // Mostrar el arreglo ordenado.
          Para i <- 1 Hasta 8 Hacer
              Escribir notas[i]
          FinPara
      
          // Calcular la mediana con las dos notas centrales.
          mediana <- (notas[4] + notas[5]) / 2
      
          // Calcular la diferencia entre la nota mayor y menor.
          diferencia <- notas[8] - notas[1]
      
          // Mostrar los resultados.
          Escribir "Mediana:", mediana
          Escribir "Nota menor:", notas[1]
          Escribir "Nota mayor:", notas[8]
          Escribir "Diferencia:", diferencia
  Fin
