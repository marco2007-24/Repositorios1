// Ejercicio 76 Recuperacion
Algoritmo Recuperacion
  Inicio
         // Definir variables y arreglo
         Definir notas, suma, promedioInicial, promedioFinal, nuevaNota Como Real
         Definir i, recuperacion, aprobados Como Entero
        notas[15]
        suma <- 0
    
        // Ingresar y validar las quince notas.
        Para i <- 1 Hasta 15 Hacer
            Repetir
                Leer notas[i]
            Hasta Que notas[i] >= 0 Y notas[i] <= 10
    
            // Acumular las notas iniciales.
            suma <- suma + notas[i]
        FinPara
    
        // Calcular el promedio inicial.
        promedioInicial <- suma / 15
        recuperan <- 0
    
        // Identificar estudiantes que necesitan recuperación.
        Para i <- 1 Hasta 15 Hacer
            Si notas[i] < 7 Entonces
                recuperan <- recuperan + 1
    
                // Ingresar y validar la nueva nota.
                Repetir
                    Leer nuevaNota
                Hasta Que nuevaNota >= 0 Y nuevaNota <= 10
    
                // Reemplazar la nota si la nueva es mayor.
                Si nuevaNota > notas[i] Entonces
                    notas[i] <- nuevaNota
                FinSi
            FinSi
        FinPara
    
        // Reiniciar el acumulador para el promedio final.
        suma <- 0
        aprobados <- 0
    
        // Calcular el promedio final y contar aprobados.
        Para i <- 1 Hasta 15 Hacer
            suma <- suma + notas[i]
    
            Si notas[i] >= 7 Entonces
                aprobados <- aprobados + 1
            FinSi
        FinPara
    
        // Calcular el promedio final.
        promedioFinal <- suma / 15
    
        // Mostrar los resultados.
        Escribir "Promedio inicial:", promedioInicial
        Escribir "Recuperan:", recuperan
        Escribir "Promedio final:", promedioFinal
        Escribir "Aprobados:", aprobados
  Fin
