//Ejercicio 69 NotaMayorMenor
Algoritmo NotaMayorMenor
  Inicio
          Definir notas Como Real
          Definir mayor, menor Como Real
          Dimension notas[5]
        
          // Ingresar las notas de los 5 estudiantes
          Para i = 1 Hasta 5 Hacer
              Escribir "Ingrese la nota: "
              Leer notas[i]
          FinPara
        
          // Inicializar la nota mayor y menor
          mayor = notas[1]
          menor = notas[1]
        
          // Comparar las notas para encontrar la mayor y menor
          Para i = 2 Hasta 5 Hacer
              Si notas[i] > mayor Entonces
                  mayor = notas[i]
              FinSi
        
              Si notas[i] < menor Entonces
                  menor = notas[i]
              FinSi
          FinPara
        
          // Mostrar la nota más alta y la más baja
          Escribir "Nota más alta: ", mayor
          Escribir "Nota más baja: ", menor
 Fin
