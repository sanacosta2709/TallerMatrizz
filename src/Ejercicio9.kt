//pseudocodigo
//INICIO
//    LEER N
//    DEFINIR matriz[N,12]
//
//    // Entrada de datos
//    PARA i <- 1 HASTA N HACER
//        PARA j <- 1 HASTA 12 HACER
//            LEER matriz[i,j]
//        FIN PARA
//    FIN PARA
//
//    totalCompania <- 0
//    DEFINIR ventasSucursal[N]
//    DEFINIR ventasMes[12]
//
//    // Inicializar acumuladores
//    PARA i <- 1 HASTA N HACER
//        ventasSucursal[i] <- 0
//    FIN PARA
//    PARA j <- 1 HASTA 12 HACER
//        ventasMes[j] <- 0
//    FIN PARA
//
//    // Recorrido de la matriz
//    PARA i <- 1 HASTA N HACER
//        PARA j <- 1 HASTA 12 HACER
//            totalCompania <- totalCompania + matriz[i,j]
//            ventasSucursal[i] <- ventasSucursal[i] + matriz[i,j]
//            ventasMes[j] <- ventasMes[j] + matriz[i,j]
//        FIN PARA
//    FIN PARA
//
//    // Encontrar sucursal que más vendió
//    maxSucursal <- 1
//    maxVentas <- ventasSucursal[1]
//    PARA i <- 2 HASTA N HACER
//        SI ventasSucursal[i] > maxVentas ENTONCES
//            maxVentas <- ventasSucursal[i]
//            maxSucursal <- i
//        FIN SI
//    FIN PARA
//
//    // Encontrar mes que menos vendió
//    minMes <- 1
//    minVentas <- ventasMes[1]
//    PARA j <- 2 HASTA 12 HACER
//        SI ventasMes[j] < minVentas ENTONCES
//            minVentas <- ventasMes[j]
//            minMes <- j
//        FIN SI
//    FIN PARA