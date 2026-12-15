// Ejercicio 79  Asistencia
Algoritmo Asistencia
  Inicio
         // Definir variables y arreglo
        Definir asistencias, suma, promedio, porcentaje Como Real
        Definir i, perfectos, faltas, mayor, menor Como Entero
        asistencias[10]
        suma <- 0
        perfectas <- 0
        faltas <- 0
    
        // Ingresar y validar las asistencias.
        Para i <- 1 Hasta 10 Hacer
            Repetir
                Leer asistencias[i]
            Hasta Que asistencias[i] >= 0 Y asistencias[i] <= 5
    
            // Acumular las asistencias.
            suma <- suma + asistencias[i]
    
            // Contar estudiantes con asistencia perfecta.
            Si asistencias[i] = 5 Entonces
                perfectas <- perfectas + 1
            FinSi
    
            // Contar estudiantes que faltaron más de dos días.
            Si asistencias[i] < 3 Entonces
                faltas <- faltas + 1
            FinSi
    
            // Identificar mayor y menor asistencia.
            Si i = 1 Entonces
                mayor <- asistencias[i]
                menor <- asistencias[i]
                posMayor <- i
                posMenor <- i
            Sino
                Si asistencias[i] > mayor Entonces
                    mayor <- asistencias[i]
                    posMayor <- i
                FinSi
                Si asistencias[i] < menor Entonces
                    menor <- asistencias[i]
                    posMenor <- i
                FinSi
            FinSi
        FinPara
    
        // Calcular el promedio y porcentaje de asistencia.
        promedio <- suma / 10
        porcentaje <- promedio * 100 / 5
    
        // Mostrar los resultados.
        Escribir promedio, porcentaje
        Escribir perfectas, faltas
        Escribir mayor, posMayor
        Escribir menor, posMenor
    
        // Mostrar advertencia si el promedio es menor al 70 %.
        Si porcentaje < 70 Entonces
            Escribir "Promedio de asistencia bajo"
        FinSi
 Fin
