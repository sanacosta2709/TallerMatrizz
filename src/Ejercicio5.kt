//psudocodigo

//INICIO
//    LEER N, M
//    LEER matriz[N][M]
//
//    ES_RALA ← VERDADERO
//
//    PARA i ← 0 HASTA N-1 HACER
//        CONTAR ← 0
//        PARA j ← 0 HASTA M-1 HACER
//            SI matriz[i][j] = 1 ENTONCES
//                CONTAR ← CONTAR + 1
//            SINO SI matriz[i][j] ≠ 0 ENTONCES
//                ES_RALA ← FALSO
//            FIN SI
//        FIN PARA
//        SI CONTAR ≠ 1 ENTONCES
//            ES_RALA ← FALSO
//        FIN SI
//    FIN PARA
//
//    PARA j ← 0 HASTA M-1 HACER
//        CONTAR ← 0
//        PARA i ← 0 HASTA N-1 HACER
//            SI matriz[i][j] = 1 ENTONCES
//                CONTAR ← CONTAR + 1
//            FIN SI
//        FIN PARA
//        SI CONTAR ≠ 1 ENTONCES
//            ES_RALA ← FALSO
//        FIN SI
//    FIN PARA
//
//    SI ES_RALA = VERDADERO ENTONCES
//        MOSTRAR "La matriz es rala"
//    SINO
//        MOSTRAR "La matriz NO es rala"
//    FIN SI
//FIN