// Ejercicion 85 CorregirNotas
Algoritmo CorregirNotas
  Inicio
          // Definir variables y arreglo
          Definir notas, suma, promedio Como Real
          Definir i, invalidas, correcciones Como Entero
          notas[10]
          invalidas <- 0
          correcciones <- 0
      
          // Ingresar las diez notas sin validación inicial.
          Para i <- 1 Hasta 10 Hacer
              Leer notas[i]
      
              // Contar las notas que están fuera del rango.
              Si notas[i] < 0 O notas[i] > 10 Entonces
                  invalidas <- invalidas + 1
              FinSi
          FinPara
      
          // Solicitar corrección solamente de las notas inválidas.
          Para i <- 1 Hasta 10 Hacer
              Si notas[i] < 0 O notas[i] > 10 Entonces
                  Repetir
                      Leer notas[i]
                  Hasta Que notas[i] >= 0 Y notas[i] <= 10
      
                  // Contar la nota que fue corregida.
                  correcciones <- correcciones + 1
              FinSi
          FinPara
      
          // Calcular el promedio de las notas corregidas.
          suma <- 0
          Para i <- 1 Hasta 10 Hacer
              suma <- suma + notas[i]
          FinPara
      
          promedio <- suma / 10
      
          // Mostrar los resultados.
          Escribir "Notas inválidas:", invalidas
          Escribir "Correcciones realizadas:", correcciones
          Escribir "Promedio final:", promedio
 Fin
