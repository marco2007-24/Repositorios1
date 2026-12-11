// Ejercicio 66 Generador de Números Primos y Suma de Serie

Algoritmo PrimosYSuma
  Inicio
         // Variables
         Definir n, i, j, contPrimos, suma Como Entero
         Definir esPrimo Como Logico
      
         // Validación de entrada
         Repetir
            Escribir "Ingrese límite N (>=2): "
            Leer n
         Hasta Que n >= 2
      
         contPrimos <- 0
         suma <- 0
      
         // Bucle para encontrar primos
         Para i <- 2 Hasta n Hacer
            esPrimo <- Verdadero
            Para j <- 2 Hasta i-1 Hacer
               Si i MOD j = 0 Entonces
                  esPrimo <- Falso
               FinSi
            FinPara
            Si esPrimo Entonces
               contPrimos <- contPrimos + 1
            FinSi
            suma <- suma + i
         FinPara
      
         // Salida
         Escribir "Cantidad de primos: ", contPrimos
         Escribir "Suma de la serie 1 a N: ", suma
 Fin
