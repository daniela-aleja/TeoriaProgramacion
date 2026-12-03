import java.util.Scanner;
public class EJ12_465 {
    private static int contadorRechazados = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = -1;
        int minGeneral = 501;
        int contEspeciales = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        double maxPromGrupo = -1.0;
        double minPromGrupo = 501.0;
        int opcionMenu;
        do {
            System.out.println("\n--- MENÚ SISTEMA DE DISTRIBUCIÓN LOGÍSTICA ---");
            System.out.println("1. Procesar nuevos grupos de entregas");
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
                    maxGeneral = -1;
                    minGeneral = 501;
                    contEspeciales = 0;
                    maxPromGrupo = -1.0;
                    minPromGrupo = 501.0;
                    contadorRechazados = 0;
                    numGrupos = validarRango(scanner, "Ingrese la cantidad de grupos de repartidores (1 - 50): ", 1, 50);
                    totalRechazados += contadorRechazados;
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n=== GRUPO DE REPARTIDORES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 501;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            contadorRechazados = 0;
                            int paquetes = validarRango(scanner, "Ingrese paquetes entregados (0 - 500) registro " + r + ": ", 0, 500);
                            rechGrupo += contadorRechazados;
                            totalValidos++;
                            sumaParcial += paquetes;
                            sumaGeneral += paquetes;
                            if (paquetes > maxParcial) maxParcial = paquetes;
                            if (paquetes < minParcial) minParcial = paquetes;
                            if (paquetes > maxGeneral) maxGeneral = paquetes;
                            if (paquetes < minGeneral) minGeneral = paquetes;
                            //Casos especiales anidados
                            if (paquetes >= 450) {
                                contEspeciales++;
                                if (r == 1) {
                                    System.out.println("  * ARRANQUE EXCEPCIONAL en registro 1");
                                } else {
                                    System.out.println("  * Registro destacado: Meta extraordinaria alcanzada.");
                                }
                            }
                            if (paquetes < 75 && r == 5) {
                                System.out.println("  ! CIERRE CRÍTICO en registro 5");
                            }
                            String categoriaReg = clasificarEntrega(paquetes);
                            System.out.println("Registro " + r + " = " + paquetes + " | Clasificación: " + categoriaReg);
                        }
                        totalRechazados += rechGrupo;
                        double promParcial = sumaParcial / 5.0;
                        String clasifGrupo = clasificarGrupo(promParcial);
                        System.out.println("\n--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total paquetes grupo : " + sumaParcial);
                        System.out.printf("Promedio del grupo   : %.2f -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Máximo del grupo     : " + maxParcial);
                        System.out.println("Mínimo del grupo     : " + minParcial);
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
                            sumaGeneral, maxGeneral, minGeneral, contEspeciales,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contEspeciales,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema logístico de forma segura...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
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
            System.out.print("Error: Valor fuera de rango (" + min + " - " + max + "). Intente nuevamente: ");
        }
    }
    public static String clasificarEntrega(int v) {
        if (v < 150) {
            if (v < 75) return "MUY BAJO";
            else        return "BAJO";
        } else {
            int rango = v / 150;
            switch (rango) {
                case 1:  return "MEDIO";
                case 2:  return "ALTO";
                default: return "EXCELENTE";
            }
        }
    }
    public static String clasificarGrupo(double promedio) {
        if (promedio < 150)      return "GRUPO BAJO";
        else if (promedio < 300) return "GRUPO MEDIO";
        else if (promedio < 450) return "GRUPO ALTO";
        else                     return "GRUPO EXCELENTE";
    }
    public static void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                             int totalRechaz, int sumaGen, int maxGen, int minGen,
                                             int especiales, int mejorGrp, double maxPromGrp,
                                             int peorGrp, double minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado datos para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        double promGen = (totalValid > 0) ? ((double) sumaGen / totalValid) : 0.0;
        double porcValid = (totalIntentos > 0) ? ((totalValid * 100.0) / totalIntentos) : 0.0;
        double porcEspeciales = (totalValid > 0) ? ((especiales * 100.0) / totalValid) : 0.0;
        String clasifGlobal;
        if (promGen < 150)      clasifGlobal = "FLOTA CON BAJO CUMPLIMIENTO";
        else if (promGen < 300) clasifGlobal = "FLOTA CON CUMPLIMIENTO MEDIO";
        else if (promGen < 450) clasifGlobal = "FLOTA CON BUEN CUMPLIMIENTO";
        else                    clasifGlobal = "FLOTA CON CUMPLIMIENTO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("             INFORME GENERAL LOGÍSTICO              ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados               : " + totalGrupos);
        System.out.println("Total paquetes entregados       : " + sumaGen);
        System.out.printf("Registros válidos               : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados            : " + totalRechaz);
        System.out.printf("Promedio general por entrega    : %.2f paquetes%n", promGen);
        System.out.println("Entrega máxima registrada       : " + maxGen + " paquetes");
        System.out.println("Entrega mínima registrada       : " + minGen + " paquetes");
        System.out.printf("Entregas especiales (450+ paq.) : %d (%.2f%%)%n", especiales, porcEspeciales);
        System.out.println("Clasificación global            : " + clasifGlobal);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre extremos       : %.2f%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}