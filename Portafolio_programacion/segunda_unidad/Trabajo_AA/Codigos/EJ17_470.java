import java.util.Scanner;
public class EJ17_470 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ17_470 programa = new EJ17_470();
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = 9;
        int minGeneral = 2001;
        int contDestacada = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        float maxPromGrupo = 9.0f;
        float minPromGrupo = 2001.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE CONTROL DE PRODUCCIÓN INDUSTRIAL ---");
            System.out.println("1. Registrar y evaluar nuevos grupos de operarios");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción: ");
            opcionMenu = sc.nextInt();
            switch (opcionMenu) {
                case 1:
                    totalValidos = 0;
                    totalRechazados = 0;
                    sumaGeneral = 0;
                    maxGeneral = 9;
                    minGeneral = 2001;
                    contDestacada = 0;
                    maxPromGrupo = 9.0f;
                    minPromGrupo = 2001.0f;

                    System.out.print("Ingrese la cantidad de grupos de operarios (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE OPERARIOS " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = 9;
                        int minParcial = 2001;
                        int rechGrupo = 0;

                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese unidades fabricadas (10 - 2000 unidades) registro " + r + ": ");
                            int unidades = sc.nextInt();
                            while (unidades < 10 || unidades > 2000) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Cantidad fuera de rango (10 - 2000 unidades). Intente nuevamente: ");
                                unidades = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += unidades;
                            sumaGeneral += unidades;
                            if (unidades > maxParcial) maxParcial = unidades;
                            if (unidades < minParcial) minParcial = unidades;
                            if (unidades > maxGeneral) maxGeneral = unidades;
                            if (unidades < minGeneral) minGeneral = unidades;
                            //Casos especiales anidados
                            if (unidades >= 1800) {
                                contDestacada++;
                                if (r == 1) {
                                    System.out.println("  * META INICIAL SUPERADA en operario 1 (Bono de Productividad)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Lote de alta producción completado!");
                                }
                            }
                            if (unidades < 300 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en operario 5 (Alerta de Baja Producción)");
                            }
                            String categoriaReg = programa.clasificarProduccion(unidades);
                            System.out.println("Operario " + r + " = " + unidades + " unidades | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Producción total grupo    : " + sumaParcial + " unidades");
                        System.out.printf("Promedio del grupo        : %.2f unidades -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Producción máxima grupo   : " + maxParcial + " unidades");
                        System.out.println("Producción mínima grupo   : " + minParcial + " unidades");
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
                            sumaGeneral, maxGeneral, minGeneral, contDestacada,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;

                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contDestacada,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;

                case 3:
                    System.out.println("Cerrando sistema de control de producción de forma segura...");
                    break;

                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }

        } while (opcionMenu != 3);

        sc.close();
    }
    public String clasificarProduccion(int unidades) {
        if (unidades < 600) {
            if (unidades < 300) return "MUY BAJO";
            else                return "BAJO";
        } else {
            int tramo = unidades / 600;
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
        if (promedio < 600.0f)       return "GRUPO BAJO";
        else if (promedio < 1200.0f) return "GRUPO MEDIO";
        else if (promedio < 1800.0f) return "GRUPO ALTO";
        else                         return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int prodDestacada, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado registros de producción para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcDestacada = (totalValid > 0) ? ((prodDestacada * 100.0f) / totalValid) : 0.0f;
        String estadoPlanta;
        if (promGen < 600.0f)       estadoPlanta = "PLANTA CON PRODUCCIÓN BAJA";
        else if (promGen < 1200.0f) estadoPlanta = "PLANTA CON PRODUCCIÓN MEDIA";
        else if (promGen < 1800.0f) estadoPlanta = "PLANTA CON BUENA PRODUCCIÓN";
        else                        estadoPlanta = "PLANTA CON PRODUCCIÓN EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE PRODUCCIÓN INDUSTRIAL     ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Total unidades fabricadas         : " + sumaGen + " unidades");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por operario     : %.2f unidades%n", promGen);
        System.out.println("Producción máxima registrada      : " + maxGen + " unidades");
        System.out.println("Producción mínima registrada      : " + minGen + " unidades");
        System.out.printf("Producción alta (1800+ unidades)  : %d (%.2f%%)%n", prodDestacada, porcDestacada);
        System.out.println("Clasificación general             : " + estadoPlanta);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f unidades)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f unidades)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f unidades%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}