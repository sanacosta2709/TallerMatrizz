//pseudocodigo
//INICIO
//    LEER N   // número de empleados
//
//    DEFINIR empleados[N,3]
//    // Columna 0 = código
//    // Columna 1 = horas normales
//    // Columna 2 = horas sobretiempo
//
//    PARA i <- 1 HASTA N HACER
//        LEER empleados[i,0]   // código
//        LEER empleados[i,1]   // horas normales
//        LEER empleados[i,2]   // horas sobretiempo
//    FIN PARA
//
//    // Procesar e imprimir resultados
//    PARA i <- 1 HASTA N HACER
//        codigo <- empleados[i,0]
//        horas_normales <- empleados[i,1]
//        horas_extra <- empleados[i,2]
//
//        pago_normales <- horas_normales * 2350
//        pago_extra <- horas_extra * 3500
//        total <- pago_normales + pago_extra
//
//        IMPRIMIR "Empleado ", codigo
//        IMPRIMIR "Horas normales: ", horas_normales,
//                 "  $: ", pago_normales
//        IMPRIMIR "Horas extra: ", horas_extra,
//                 "  $: ", pago_extra
//        IMPRIMIR "Total a pagar: ", total
//        IMPRIMIR "--------------------------"
//    FIN PARA
//FIN