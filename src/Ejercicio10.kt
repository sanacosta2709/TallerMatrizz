//pseudocodigo
//INICIO
//    LEER M
//    DEFINIR C[M,6]       // Matriz de calificaciones
//    DEFINIR promedio[M]  // Promedio de cada estudiante
//    DEFINIR aprueba[6]   // Estudiantes que aprueban cada materia
//    DEFINIR reprueba[6]  // Estudiantes que reprueban cada materia
//
//    // Inicializar contadores
//    PARA j <- 1 HASTA 6 HACER
//        aprueba[j] <- 0
//        reprueba[j] <- 0
//    FIN PARA
//
//    // Lectura de datos
//    PARA i <- 1 HASTA M HACER
//        PARA j <- 1 HASTA 6 HACER
//            LEER C[i,j]
//        FIN PARA
//    FIN PARA
//
//    // Procesar información
//    PARA i <- 1 HASTA M HACER
//        suma <- 0
//        PARA j <- 1 HASTA 6 HACER
//            suma <- suma + C[i,j]
//
//            SI C[i,j] >= 3.0 ENTONCES
//                aprueba[j] <- aprueba[j] + 1
//            SINO
//                reprueba[j] <- reprueba[j] + 1
//            FIN SI
//        FIN PARA
//        promedio[i] <- suma / 6
//    FIN PARA
//
//    // Salidas
//    PARA i <- 1 HASTA M HACER
//        IMPRIMIR "Promedio del estudiante ", i, " = ", promedio[i]
//    FIN PARA
//
//    PARA j <- 1 HASTA 6 HACER
//        IMPRIMIR "Materia ", j, ": Aprobados = ", aprueba[j],
//                 ", Reprobados = ", reprueba[j]
//    FIN PARA
//FIN