import java.util.Scanner;
public class EJ12_465 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ12_465 programa = new EJ12_465();
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = -1;
        int minGeneral = 501;
        int contExpress = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        float maxPromGrupo = -1.0f;
        float minPromGrupo = 501.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE DISTRIBUCIÓN LOGÍSTICA ---");
            System.out.println("1. Registrar y evaluar nuevos grupos de repartidores");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción: ");
            opcionMenu = sc.nextInt();
            switch (opcionMenu) {
                case 1:
                    totalValidos = 0;
                    totalRechazados = 0;
                    sumaGeneral = 0;
                    maxGeneral = -1;
                    minGeneral = 501;
                    contExpress = 0;
                    maxPromGrupo = -1.0f;
                    minPromGrupo = 501.0f;
                    System.out.print("Ingrese la cantidad de grupos de repartidores (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE REPARTIDORES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 501;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese entregas realizadas (0 - 500 paquetes) registro " + r + ": ");
                            int paquetes = sc.nextInt();
                            while (paquetes < 0 || paquetes > 500) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Cantidad fuera de rango (0 - 500 paquetes). Intente nuevamente: ");
                                paquetes = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += paquetes;
                            sumaGeneral += paquetes;
                            if (paquetes > maxParcial) maxParcial = paquetes;
                            if (paquetes < minParcial) minParcial = paquetes;
                            if (paquetes > maxGeneral) maxGeneral = paquetes;
                            if (paquetes < minGeneral) minGeneral = paquetes;
                            //Casos especiales anidados
                            if (paquetes >= 450) {
                                contExpress++;
                                if (r == 1) {
                                    System.out.println("  * DESPACHO INICIAL EXPRESS en repartidor 1 (Bono de Eficiencia)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Meta de entrega express alcanzada!");
                                }
                            }
                            if (paquetes < 50 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en repartidor 5 (Alerta de Baja Entrega)");
                            }
                            String categoriaReg = programa.clasificarEntrega(paquetes);
                            System.out.println("Repartidor " + r + " = " + paquetes + " paquetes | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total paquetes grupo      : " + sumaParcial + " paquetes");
                        System.out.printf("Promedio del grupo        : %.2f paquetes -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Entrega máxima grupo      : " + maxParcial + " paquetes");
                        System.out.println("Entrega mínima grupo      : " + minParcial + " paquetes");
                        if (promParcial > maxPromGrupo) {
                            maxPromGrupo = promParcial;
                            mejorGrupo = g;
                        }
                        if (promParcial < minPromGrupo) {
                            minPromGrupo = promParcial;
                            peorGrupo = g;
                        }
                    }
                    hayDatos = true;
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contExpress,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contExpress,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de distribución logística de forma segura...");
                    break;

                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarEntrega(int paquetes) {
        if (paquetes < 150) {
            if (paquetes < 50) return "MUY BAJO";
            else               return "BAJO";
        } else {
            int tramo = paquetes / 150;
            switch (tramo) {
                case 1:
                    return "MEDIO";
                case 2:
                    return "ALTO";
                default:
                    return "EXCELENTE";
            }
        }
    }
    public String clasificarGrupo(float promedio) {
        if (promedio < 150.0f)      return "GRUPO BAJO";
        else if (promedio < 300.0f) return "GRUPO MEDIO";
        else if (promedio < 450.0f) return "GRUPO ALTO";
        else                        return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int entregasExpress, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado entregas para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcExpress = (totalValid > 0) ? ((entregasExpress * 100.0f) / totalValid) : 0.0f;
        String estadoLogistica;
        if (promGen < 150.0f)      estadoLogistica = "DISTRIBUCIÓN LOGÍSTICA CON CUMPLIMIENTO BAJO";
        else if (promGen < 300.0f) estadoLogistica = "DISTRIBUCIÓN LOGÍSTICA CON CUMPLIMIENTO MEDIO";
        else if (promGen < 450.0f) estadoLogistica = "BUEN CUMPLIMIENTO DE DISTRIBUCIÓN LOGÍSTICA";
        else                       estadoLogistica = "CUMPLIMIENTO LOGÍSTICO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE DISTRIBUCIÓN LOGÍSTICA    ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Total paquetes entregados         : " + sumaGen + " paquetes");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por repartidor   : %.2f paquetes%n", promGen);
        System.out.println("Entrega máxima registrada         : " + maxGen + " paquetes");
        System.out.println("Entrega mínima registrada         : " + minGen + " paquetes");
        System.out.printf("Rutas express (450+ paquetes)     : %d (%.2f%%)%n", entregasExpress, porcExpress);
        System.out.println("Clasificación general             : " + estadoLogistica);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f paquetes)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f paquetes)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f paquetes%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}