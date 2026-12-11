//Ejercicio 68 PromedioPrecios
Algoritmo PromedioPrecios
  Inicio
          Definir n, i Como Entero
          Definir suma, promedio Como Real
      
          // Ingresar la cantidad de productos
          Escribir "Ingrese la cantidad de productos"
          Leer n
      
          Dimension precios[n]
          suma = 0
      
          // Ingresar precios y acumular el total
          Para i = 1 Hasta n Hacer
              Escribir "Ingrese el precio del producto"
              Leer precios[i]
              suma = suma + precios[i]
          FinPara
      
          // Calcular el promedio de los precios
          promedio = suma / n
      
          // Mostrar el total y el promedio
          Escribir "Total: ", suma
          Escribir "Promedio: ", promedio
 Fin
