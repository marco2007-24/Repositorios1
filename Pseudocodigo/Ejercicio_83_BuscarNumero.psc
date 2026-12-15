// Ejercicio 83 BuscarNumero
Algoritmo BuscarNumero
  Inicio
           // Definir variables y arreglo
          Definir numeros, buscado, cantidad, i Como Entero
          Definir porcentaje Como Real
           numeros[12]
          contador <- 0
      
          // Ingresar los doce números.
          Para i <- 1 Hasta 12 Hacer
              Leer numeros[i]
          FinPara
      
          // Solicitar el número que se desea buscar.
          Leer buscado
      
          // Recorrer el arreglo para encontrar coincidencias.
          Para i <- 1 Hasta 12 Hacer
              Si numeros[i] = buscado Entonces
                  contador <- contador + 1
      
                  // Mostrar cada posición encontrada.
                  Escribir "Posición:", i
              FinSi
          FinPara
      
          // Comprobar si el número existe.
          Si contador = 0 Entonces
              Escribir "El número no existe"
          Sino
              // Calcular el porcentaje de aparición.
              porcentaje <- contador * 100 / 12
              Escribir "Cantidad:", contador
              Escribir "Porcentaje:", porcentaje
          FinSi
    Fin
