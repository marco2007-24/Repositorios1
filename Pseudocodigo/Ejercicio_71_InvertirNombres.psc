// Ejercicio 71 InvertirNombres
Algoritmo InvertirNombres
  Inicio
          Definir n, i Como Entero
          Definir nombres Como Cadena
      
          // Ingresar la cantidad de estudiantes
          Escribir "Ingrese la cantidad de estudiantes"
          Leer n
      
          nombres[n]
      
          // Ingresar los nombres de los estudiantes
          Para i = 1 Hasta n Hacer
              Escribir "Ingrese el nombre: "
              Leer nombres[i]
          FinPara
      
          // Mostrar los nombres en orden inverso
          Escribir "Nombres en orden inverso:"
      
          Para i = n Hasta 1 Con Paso -1 Hacer
              Escribir nombres[i]
          FinPara
 Fin
