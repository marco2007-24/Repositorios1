//Ejercicio 78  Edades
Algoritmo Edades
  Inicio
          // Definir variables y arreglo
          Definir edades, suma, promedio Como Real
          Definir i, menores, adultos, mayores, frecuencia, frecuenciaMax, moda Como Entero
          edades[20]
          suma <- 0
          menores <- 0
          entre <- 0
          mayores <- 0
      
          // Ingresar y validar las edades.
          Para i <- 1 Hasta 20 Hacer
              Repetir
                  Leer edades[i]
              Hasta Que edades[i] >= 15 Y edades[i] <= 40
      
              // Acumular las edades.
              suma <- suma + edades[i]
      
              // Clasificar las edades por rangos.
              Si edades[i] < 18 Entonces
                  menores <- menores + 1
              Sino
                  Si edades[i] <= 25 Entonces
                      entre <- entre + 1
                  Sino
                      mayores <- mayores + 1
                  FinSi
              FinSi
          FinPara
      
          // Calcular el promedio.
          promedio <- suma / 20
      
          // Buscar la edad que más se repite.
          moda <- edades[1]
          frecuenciaMayor <- 0
      
          Para i <- 1 Hasta 20 Hacer
              frecuencia <- 0
      
              Para j <- 1 Hasta 20 Hacer
                  Si edades[i] = edades[j] Entonces
                      frecuencia <- frecuencia + 1
                  FinSi
              FinPara
      
              Si frecuencia > frecuenciaMayor Entonces
                  frecuenciaMayor <- frecuencia
                  moda <- edades[i]
              FinSi
          FinPara
      
          // Mostrar los resultados.
          Escribir promedio
          Escribir menores, entre, mayores
          Escribir moda
 Fin
