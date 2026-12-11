//Ejercicio 70 NotasSobrePromedio
Algoritmo NotasSobrePromedio
  Inicio
          Definir n, i, contador Como Entero
          Definir suma, promedio Como Real
      
          // Ingresar la cantidad de estudiantes
          Escribir "Ingrese la cantidad de estudiantes"
          Leer n
      
          Dimension notas[n]
          suma = 0
          contador = 0
      
          // Ingresar las notas y acumular la suma
          Para i = 1 Hasta n Hacer
              Escribir "Ingrese la nota: "
              Leer notas[i]
              suma = suma + notas[i]
          FinPara
      
          // Calcular el promedio del grupo
          promedio = suma / n
      
          // Contar las notas que superan el promedio
          Para i = 1 Hasta n Hacer
              Si notas[i] > promedio Entonces
                  contador = contador + 1
              FinSi
          FinPara
      
          // Mostrar el promedio y la cantidad de notas superiores
          Escribir "Promedio: ", promedio
          Escribir "Notas por encima del promedio: ", contador
Fin
