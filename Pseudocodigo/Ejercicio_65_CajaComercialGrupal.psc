//  Ejercico 65 Menú de Caja de Comercio Local

Algoritmo MenuCajaComercio
  Inicio
         // Variables
         Definir opcion Como Entero
         Definir monto, total, descuento Como Real
         total <- 0
      
         // Menú 
         Hacer
            Escribir "1. Registrar venta  2. Aplicar descuento  3. Ver total  4. Salir"
            Leer opcion
            Si opcion = 1 Entonces
               Escribir "Monto de la venta: "
               Leer monto
               total <- total + monto
            SiNo
               Si opcion = 2 Entonces
                  Escribir "Porcentaje de descuento: "
                  Leer descuento
                  total <- total - (total * descuento / 100)
               SiNo
                  Si opcion = 3 Entonces
                     Escribir "Total actual: $", total
                  SiNo
                     Si opcion <> 4 Entonces
                        Escribir "Opción inválida"
                     FinSi
                  FinSi
               FinSi
            FinSi
         Hasta Que opcion = 4
         Escribir "Total final del día: $", total
 Fin
