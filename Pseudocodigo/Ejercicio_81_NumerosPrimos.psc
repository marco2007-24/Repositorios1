//Ejercicio 81 NumerosPrimos
Algoritmo NumerosPrimos
  Inicio
           // Definir variables y arreglo
          Definir numeros, i, j, divisores, primos, suma Como Entero
          Definir esPrimo Como Logico
           numeros[10]
          cantidadPrimos <- 0
          sumaPrimos <- 0
      
          // Ingresar los diez números positivos.
          Para i <- 1 Hasta 10 Hacer
              Repetir
                  Leer numeros[i]
              Hasta Que numeros[i] > 0
          FinPara
      
          // Comprobar cuáles números son primos.
          Para i <- 1 Hasta 10 Hacer
              primo <- Verdadero
      
              Si numeros[i] < 2 Entonces
                  primo <- Falso
              Sino
                  Para j <- 2 Hasta numeros[i] - 1 Hacer
                      Si numeros[i] MOD j = 0 Entonces
                          primo <- Falso
                      FinSi
                  FinPara
              FinSi
      
              // Contar, sumar y mostrar los números primos.
              Si primo = Verdadero Entonces
                  cantidadPrimos <- cantidadPrimos + 1
                  sumaPrimos <- sumaPrimos + numeros[i]
                  Escribir numeros[i], i
              FinSi
          FinPara
      
          // Indicar si la mayoría son números primos.
          Si cantidadPrimos > 5 Entonces
              Escribir "La mayoría son primos"
          Sino
              Escribir "La mayoría no son primos"
          FinSi
      
          // Mostrar la cantidad y suma de primos.
          Escribir cantidadPrimos, sumaPrimos
  Fin
