import java.util.Scanner;
public class EJ17_470 {
    private static int contadorRechazados = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = 9;
        int minGeneral = 2001;
        int contOptima = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        double maxPromGrupo = 9.0;
        double minPromGrupo = 2001.0;
        int opcionMenu;
        do {
            System.out.println("\n--- MENÚ SISTEMA DE CONTROL DE PRODUCCIÓN INDUSTRIAL ---");
            System.out.println("1. Registrar y supervisar nuevos grupos de operarios");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Entrada inválida. Ingrese un número (1-3): ");
                scanner.next();
            }
            opcionMenu = scanner.nextInt();
            switch (opcionMenu) {
                case 1:
                    totalValidos = 0;
                    totalRechazados = 0;
                    sumaGeneral = 0;
                    maxGeneral = 9;
                    minGeneral = 2001;
                    contOptima = 0;
                    maxPromGrupo = 9.0;
                    minPromGrupo = 2001.0;
                    contadorRechazados = 0;
                    numGrupos = validarRango(scanner, "Ingrese la cantidad de grupos de operarios (1 - 30): ", 1, 30);
                    totalRechazados += contadorRechazados;
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n=== GRUPO DE OPERARIOS " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = 9;
                        int minParcial = 2001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            contadorRechazados = 0;
                            int prod = validarRango(scanner, "Ingrese unidades fabricadas (10 - 2000 uds.) registro " + r + ": ", 10, 2000);
                            rechGrupo += contadorRechazados;
                            totalValidos++;
                            sumaParcial += prod;
                            sumaGeneral += prod;
                            if (prod > maxParcial) maxParcial = prod;
                            if (prod < minParcial) minParcial = prod;
                            if (prod > maxGeneral) maxGeneral = prod;
                            if (prod < minGeneral) minGeneral = prod;
                            //Casos especiales anidados
                            if (prod >= 1800) {
                                contOptima++;
                                if (r == 1) {
                                    System.out.println("  * ARRANQUE ÓPTIMO en operario 1 (Bono de Productividad)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Meta de producción óptima alcanzada!");
                                }
                            }
                            if (prod < 250 && r == 5) {
                                System.out.println("  ! CIERRE CRÍTICO en operario 5 (Alerta de Baja Producción)");
                            }
                            String categoriaReg = clasificarProduccion(prod);
                            System.out.println("Operario " + r + " = " + prod + " uds. | Clasificación: " + categoriaReg);
                        }
                        totalRechazados += rechGrupo;
                        double promParcial = sumaParcial / 5.0;
                        String clasifGrupo = clasificarGrupo(promParcial);
                        System.out.println("\n--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total unidades grupo      : " + sumaParcial + " uds.");
                        System.out.printf("Promedio del grupo        : %.2f uds. -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Producción máxima grupo   : " + maxParcial + " uds.");
                        System.out.println("Producción mínima grupo   : " + minParcial + " uds.");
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
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contOptima,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contOptima,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de control de producción industrial...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        scanner.close();
    }
    public static int validarRango(Scanner scanner, String mensaje, int min, int max) {
        int dato;
        System.out.print(mensaje);
        while (true) {
            if (scanner.hasNextInt()) {
                dato = scanner.nextInt();
                if (dato >= min && dato <= max) {
                    return dato;
                }
            } else {
                scanner.next();
            }
            contadorRechazados++;
            System.out.print("Error: Producción fuera de rango (" + min + " - " + max + " uds.). Intente nuevamente: ");
        }
    }
    public static String clasificarProduccion(int prod) {
        if (prod < 600) {
            if (prod < 250) return "MUY BAJO";
            else            return "BAJO";
        } else {
            int tramo = prod / 600;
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
    public static String clasificarGrupo(double promedio) {
        if (promedio < 600)       return "GRUPO BAJO";
        else if (promedio < 1200) return "GRUPO MEDIO";
        else if (promedio < 1800) return "GRUPO ALTO";
        else                      return "GRUPO EXCELENTE";
    }
    public static void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                             int totalRechaz, int sumaGen, int maxGen, int minGen,
                                             int prodOptima, int mejorGrp, double maxPromGrp,
                                             int peorGrp, double minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado registros de producción para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        double promGen = (totalValid > 0) ? ((double) sumaGen / totalValid) : 0.0;
        double porcValid = (totalIntentos > 0) ? ((totalValid * 100.0) / totalIntentos) : 0.0;
        double porcOptima = (totalValid > 0) ? ((prodOptima * 100.0) / totalValid) : 0.0;
        String estadoPlanta;
        if (promGen < 600)       estadoPlanta = "PLANTA CON RENDIMIENTO BAJO";
        else if (promGen < 1200) estadoPlanta = "PLANTA CON RENDIMIENTO MEDIO";
        else if (promGen < 1800) estadoPlanta = "PLANTA CON BUEN RENDIMIENTO";
        else                     estadoPlanta = "PLANTA CON RENDIMIENTO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("      INFORME GENERAL DE PRODUCCIÓN INDUSTRIAL      ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Total unidades fabricadas         : " + sumaGen + " uds.");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general de producción    : %.2f uds.%n", promGen);
        System.out.println("Producción máxima registrada      : " + maxGen + " uds.");
        System.out.println("Producción mínima registrada      : " + minGen + " uds.");
        System.out.printf("Producción óptima (1800+ uds.)    : %d (%.2f%%)%n", prodOptima, porcOptima);
        System.out.println("Clasificación general             : " + estadoPlanta);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f uds.)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f uds.)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f uds.%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}