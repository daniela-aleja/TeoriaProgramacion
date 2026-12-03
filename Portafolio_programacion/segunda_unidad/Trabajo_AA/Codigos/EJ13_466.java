import java.util.Scanner;
public class EJ13_466 {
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
        int contHonor = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        double maxPromGrupo = -1.0;
        double minPromGrupo = 101.0;
        int opcionMenu;
        do {
            System.out.println("\n--- MENÚ SISTEMA DE CALIFICACIONES ACADÉMICAS ---");
            System.out.println("1. Registrar y clasificar nuevos grupos");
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
                    contHonor = 0;
                    maxPromGrupo = -1.0;
                    minPromGrupo = 101.0;
                    contadorRechazados = 0;
                    numGrupos = validarRango(scanner, "Ingrese la cantidad de grupos de estudiantes (1 - 30): ", 1, 30);
                    totalRechazados += contadorRechazados;
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n=== GRUPO DE ESTUDIANTES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 101;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            contadorRechazados = 0;
                            int promedioEst = validarRango(scanner, "Ingrese promedio del estudiante (0 - 100) registro " + r + ": ", 0, 100);
                            rechGrupo += contadorRechazados;
                            totalValidos++;
                            sumaParcial += promedioEst;
                            sumaGeneral += promedioEst;
                            if (promedioEst > maxParcial) maxParcial = promedioEst;
                            if (promedioEst < minParcial) minParcial = promedioEst;
                            if (promedioEst > maxGeneral) maxGeneral = promedioEst;
                            if (promedioEst < minGeneral) minGeneral = promedioEst;
                            //Casos especiales anidados
                            if (promedioEst >= 95) {
                                contHonor++;
                                if (r == 1) {
                                    System.out.println("  * ARRANQUE SOBRESALIENTE en estudiante 1 (Cuadro de Honor)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Cuadro de Honor alcanzado!");
                                }
                            }
                            if (promedioEst < 40 && r == 5) {
                                System.out.println("  ! CIERRE CRÍTICO en estudiante 5 (Alerta Académica)");
                            }
                            String categoriaReg = clasificarCalificacion(promedioEst);
                            System.out.println("Estudiante " + r + " = " + promedioEst + " | Clasificación: " + categoriaReg);
                        }
                        totalRechazados += rechGrupo;
                        double promParcial = sumaParcial / 5.0;
                        String clasifGrupo = clasificarGrupo(promParcial);
                        System.out.println("\n--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total puntos del grupo : " + sumaParcial);
                        System.out.printf("Promedio del grupo     : %.2f pts -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Promedio máximo grupo  : " + maxParcial + " pts");
                        System.out.println("Promedio mínimo grupo  : " + minParcial + " pts");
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
                            sumaGeneral, maxGeneral, minGeneral, contHonor,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contHonor,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de calificaciones académicas...");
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
            System.out.print("Error: Calificación fuera de rango (" + min + " - " + max + "). Intente nuevamente: ");
        }
    }
    public static String clasificarCalificacion(int prom) {
        if (prom < 60) {
            if (prom < 40) return "MUY BAJO";
            else           return "BAJO";
        } else {
            int decena = prom / 10;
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
                                             int cuadrosHonor, int mejorGrp, double maxPromGrp,
                                             int peorGrp, double minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado calificaciones para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        double promGen = (totalValid > 0) ? ((double) sumaGen / totalValid) : 0.0;
        double porcValid = (totalIntentos > 0) ? ((totalValid * 100.0) / totalIntentos) : 0.0;
        double porcHonor = (totalValid > 0) ? ((cuadrosHonor * 100.0) / totalValid) : 0.0;
        String estadoInstitucional;
        if (promGen < 60)      estadoInstitucional = "RENDIMIENTO ACADÉMICO BAJO";
        else if (promGen < 80) estadoInstitucional = "RENDIMIENTO ACADÉMICO MEDIO";
        else if (promGen < 90) estadoInstitucional = "BUEN RENDIMIENTO ACADÉMICO";
        else                   estadoInstitucional = "RENDIMIENTO ACADÉMICO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE CALIFICACIONES            ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Acumulado total de puntos         : " + sumaGen);
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general institucional    : %.2f pts%n", promGen);
        System.out.println("Promedio máximo registrado        : " + maxGen + " pts");
        System.out.println("Promedio mínimo registrado        : " + minGen + " pts");
        System.out.printf("Cuadro de honor (95+ pts)         : %d (%.2f%%)%n", cuadrosHonor, porcHonor);
        System.out.println("Clasificación general             : " + estadoInstitucional);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f pts)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f pts)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f pts%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}