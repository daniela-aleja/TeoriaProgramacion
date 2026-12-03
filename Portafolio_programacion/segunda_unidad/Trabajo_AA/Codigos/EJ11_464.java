import java.util.Scanner;
public class EJ11_464 {
    private static int contadorRechazados = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = -1;
        int minGeneral = 101;
        int contMenciones = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        double maxPromGrupo = -1.0;
        double minPromGrupo = 101.0;
        int opcionMenu;
        do {
            System.out.println("\n--- MENÚ ADMINISTRACIÓN DE ACADEMIA ---");
            System.out.println("1. Registrar y evaluar nuevos grupos");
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
                    minGeneral = 101;
                    contMenciones = 0;
                    maxPromGrupo = -1.0;
                    minPromGrupo = 101.0;
                    contadorRechazados = 0;
                    numGrupos = validarRango(scanner, "Ingrese la cantidad de grupos a evaluar (1 - 30): ", 1, 30);
                    totalRechazados += contadorRechazados;
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n=== GRUPO ACADÉMICO " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 101;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            contadorRechazados = 0;
                            int puntos = validarRango(scanner, "Ingrese puntaje obtenido (0 - 100) participante " + r + ": ", 0, 100);
                            rechGrupo += contadorRechazados;
                            totalValidos++;
                            sumaParcial += puntos;
                            sumaGeneral += puntos;
                            if (puntos > maxParcial) maxParcial = puntos;
                            if (puntos < minParcial) minParcial = puntos;
                            if (puntos > maxGeneral) maxGeneral = puntos;
                            if (puntos < minGeneral) minGeneral = puntos;
                            //Casos especiales anidados
                            if (puntos >= 95) {
                                contMenciones++;
                                if (r == 1) {
                                    System.out.println("  * INICIO DESTACADO en participante 1 (Mención de Honor)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Mención de Honor otorgada!");
                                }
                            }
                            if (puntos < 40 && r == 5) {
                                System.out.println("  ! CIERRE CRÍTICO en participante 5");
                            }
                            String categoriaReg = clasificarEvaluacion(puntos);
                            System.out.println("Participante " + r + " = " + puntos + " | Clasificación: " + categoriaReg);
                        }
                        totalRechazados += rechGrupo;
                        double promParcial = sumaParcial / 5.0;
                        String clasifGrupo = clasificarGrupo(promParcial);
                        System.out.println("\n--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total puntos del grupo : " + sumaParcial);
                        System.out.printf("Promedio del grupo     : %.2f pts -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Nota máxima del grupo  : " + maxParcial + " pts");
                        System.out.println("Nota mínima del grupo  : " + minParcial + " pts");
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
                            sumaGeneral, maxGeneral, minGeneral, contMenciones,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contMenciones,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Finalizando sistema de administración académica...");
                    break;
                default:
                    System.out.println("Opción incorrecta. Por favor ingrese 1, 2 o 3.");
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
            System.out.print("Error: Dato fuera de rango (" + min + " - " + max + "). Intente nuevamente: ");
        }
    }
    public static String clasificarEvaluacion(int p) {
        if (p < 60) {
            if (p < 40) return "MUY BAJO";
            else        return "BAJO";
        } else {
            int decena = p / 10;
            switch (decena) {
                case 6:
                case 7:  return "MEDIO";
                case 8:  return "ALTO";
                default: return "EXCELENTE";
            }
        }
    }
    public static String clasificarGrupo(double promedio) {
        if (promedio < 60)      return "GRUPO BAJO";
        else if (promedio < 80) return "GRUPO MEDIO";
        else if (promedio < 90) return "GRUPO ALTO";
        else                    return "GRUPO EXCELENTE";
    }
    public static void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                             int totalRechaz, int sumaGen, int maxGen, int minGen,
                                             int menciones, int mejorGrp, double maxPromGrp,
                                             int peorGrp, double minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: No existen registros procesados para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        double promGen = (totalValid > 0) ? ((double) sumaGen / totalValid) : 0.0;
        double porcValid = (totalIntentos > 0) ? ((totalValid * 100.0) / totalIntentos) : 0.0;
        double porcMenciones = (totalValid > 0) ? ((menciones * 100.0) / totalValid) : 0.0;
        String estadoAcademia;
        if (promGen < 60)      estadoAcademia = "ACADEMIA CON RENDIMIENTO BAJO";
        else if (promGen < 80) estadoAcademia = "ACADEMIA CON RENDIMIENTO MEDIO";
        else if (promGen < 90) estadoAcademia = "ACADEMIA CON BUEN RENDIMIENTO";
        else                   estadoAcademia = "ACADEMIA CON RENDIMIENTO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("          INFORME GENERAL DE LA ACADEMIA            ");
        System.out.println("====================================================");
        System.out.println("Grupos evaluados                  : " + totalGrupos);
        System.out.println("Acumulado total de puntos         : " + sumaGen);
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general institucional    : %.2f pts%n", promGen);
        System.out.println("Calificación máxima registrada    : " + maxGen + " pts");
        System.out.println("Calificación mínima registrada    : " + minGen + " pts");
        System.out.printf("Menciones de honor (95+ pts)      : %d (%.2f%%)%n", menciones, porcMenciones);
        System.out.println("Clasificación general             : " + estadoAcademia);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Grupo destacado: Grupo %d (Promedio: %.2f pts)%n", mejorGrp, maxPromGrp);
        System.out.printf("Grupo a reforzar: Grupo %d (Promedio: %.2f pts)%n", peorGrp, minPromGrp);
        System.out.printf("Brecha entre grupos               : %.2f pts%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}