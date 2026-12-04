import java.util.Scanner;
public class EJ20_473 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ20_473 programa = new EJ20_473();
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = 0;
        int minGeneral = 1001;
        int contPicos = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        float maxPromGrupo = 0.0f;
        float minPromGrupo = 1001.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE CONTROL DE CONSUMO ELÉCTRICO ---");
            System.out.println("1. Registrar y analizar nuevos grupos de medidores");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción: ");
            opcionMenu = sc.nextInt();
            switch (opcionMenu) {
                case 1:
                    totalValidos = 0;
                    totalRechazados = 0;
                    sumaGeneral = 0;
                    maxGeneral = 0;
                    minGeneral = 1001;
                    contPicos = 0;
                    maxPromGrupo = 0.0f;
                    minPromGrupo = 1001.0f;
                    System.out.print("Ingrese la cantidad de grupos de medidores (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE MEDIDORES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = 0;
                        int minParcial = 1001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese consumo eléctrico (1 - 1000 kWh) registro " + r + ": ");
                            int consumo = sc.nextInt();
                            while (consumo < 1 || consumo > 1000) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Consumo fuera de rango (1 - 1000 kWh). Intente nuevamente: ");
                                consumo = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += consumo;
                            sumaGeneral += consumo;
                            if (consumo > maxParcial) maxParcial = consumo;
                            if (consumo < minParcial) minParcial = consumo;
                            if (consumo > maxGeneral) maxGeneral = consumo;
                            if (consumo < minGeneral) minGeneral = consumo;
                            // Casos especiales anidados
                            if (consumo >= 900) {
                                contPicos++;
                                if (r == 1) {
                                    System.out.println("  * PICO INICIAL DE CARGA en medidor 1 (Revisión de Transformador)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Pico de consumo crítico detectado!");
                                }
                            }
                            if (consumo < 150 && r == 5) {
                                System.out.println("CIERRE DE AHORRO en medidor 5 (Baja Demanda Energética)");
                            }
                            String categoriaReg = programa.clasificarConsumo(consumo);
                            System.out.println("Medidor " + r + " = " + consumo + " kWh | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Consumo total grupo       : " + sumaParcial + " kWh");
                        System.out.printf("Promedio del grupo        : %.2f kWh -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Consumo máximo grupo      : " + maxParcial + " kWh");
                        System.out.println("Consumo mínimo grupo      : " + minParcial + " kWh");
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
                            sumaGeneral, maxGeneral, minGeneral, contPicos,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contPicos,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de control eléctrico de forma segura...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);

        sc.close();
    }
    public String clasificarConsumo(int consumo) {
        if (consumo < 300) {
            if (consumo < 150) return "MUY BAJO";
            else               return "BAJO";
        } else {
            int tramo = consumo / 300;
            switch (tramo) {
                case 1:
                    return "MEDIO";
                case 2:
                    return "ALTO";
                default:
                    return "CRÍTICO";
            }
        }
    }
    public String clasificarGrupo(float promedio) {
        if (promedio < 300.0f)      return "GRUPO ECONÓMICO";
        else if (promedio < 600.0f) return "GRUPO MODERADO";
        else if (promedio < 900.0f) return "GRUPO ELEVADO";
        else                        return "GRUPO CRÍTICO";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int picosConsumo, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado registros de consumo para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcPicos = (totalValid > 0) ? ((picosConsumo * 100.0f) / totalValid) : 0.0f;
        String estadoRed;
        if (promGen < 300.0f)      estadoRed = "RED ELÉCTRICA CON CONSUMO ÓPTIMO";
        else if (promGen < 600.0f) estadoRed = "RED ELÉCTRICA CON CONSUMO MODERADO";
        else if (promGen < 900.0f) estadoRed = "RED ELÉCTRICA CON CONSUMO ELEVADO";
        else                       estadoRed = "RED ELÉCTRICA EN SOBRECARGA CRÍTICA";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE CONSUMO ELÉCTRICO         ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Consumo total acumulado           : " + sumaGen + " kWh");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por medidor      : %.2f kWh%n", promGen);
        System.out.println("Consumo máximo registrado         : " + maxGen + " kWh");
        System.out.println("Consumo mínimo registrado         : " + minGen + " kWh");
        System.out.printf("Picos de consumo (900+ kWh)       : %d (%.2f%%)%n", picosConsumo, porcPicos);
        System.out.println("Clasificación general             : " + estadoRed);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mayor consumo: Grupo %d (Promedio: %.2f kWh)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor consumo: Grupo %d (Promedio: %.2f kWh)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f kWh%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}