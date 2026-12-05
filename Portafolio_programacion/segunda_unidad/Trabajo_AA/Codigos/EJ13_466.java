import java.util.Scanner;
public class EJ13_466 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ13_466 programa = new EJ13_466();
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
        float maxPromGrupo = -1.0f;
        float minPromGrupo = 101.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE CALIFICACIONES ACADÉMICAS ---");
            System.out.println("1. Registrar y evaluar nuevos grupos de estudiantes");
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
                    minGeneral = 101;
                    contHonor = 0;
                    maxPromGrupo = -1.0f;
                    minPromGrupo = 101.0f;
                    System.out.print("Ingrese la cantidad de grupos de estudiantes (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE ESTUDIANTES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 101;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese promedio en puntos (0 - 100) registro " + r + ": ");
                            int nota = sc.nextInt();
                            while (nota < 0 || nota > 100) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Calificación fuera de rango (0 - 100 puntos). Intente nuevamente: ");
                                nota = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += nota;
                            sumaGeneral += nota;
                            if (nota > maxParcial) maxParcial = nota;
                            if (nota < minParcial) minParcial = nota;
                            if (nota > maxGeneral) maxGeneral = nota;
                            if (nota < minGeneral) minGeneral = nota;
                            //Casos especiales anidados
                            if (nota >= 90) {
                                contHonor++;
                                if (r == 1) {
                                    System.out.println("  * EXCELENCIA INICIAL en estudiante 1 (Mención de Honor)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Calificación sobresaliente registrada!");
                                }
                            }
                            if (nota < 40 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en estudiante 5 (Alerta de Reprobación)");
                            }
                            String categoriaReg = programa.clasificarNota(nota);
                            System.out.println("Estudiante " + r + " = " + nota + " puntos | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Puntaje total grupo       : " + sumaParcial + " puntos");
                        System.out.printf("Promedio del grupo        : %.2f puntos -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Nota máxima grupo         : " + maxParcial + " puntos");
                        System.out.println("Nota mínima grupo         : " + minParcial + " puntos");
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
                            sumaGeneral, maxGeneral, minGeneral, contHonor,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contHonor,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de calificaciones de forma segura...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarNota(int nota) {
        if (nota < 60) {
            if (nota < 40) return "MUY BAJO";
            else           return "BAJO";
        } else {
            int tramo = nota / 15;
            switch (tramo) {
                case 4:
                    return "MEDIO";
                case 5:
                    return "ALTO";
                default:
                    return "EXCELENTE";
            }
        }
    }
    public String clasificarGrupo(float promedio) {
        if (promedio < 60.0f)      return "GRUPO BAJO";
        else if (promedio < 75.0f) return "GRUPO MEDIO";
        else if (promedio < 90.0f) return "GRUPO ALTO";
        else                       return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int cuadroHonor, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado calificaciones para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcHonor = (totalValid > 0) ? ((cuadroHonor * 100.0f) / totalValid) : 0.0f;
        String estadoAcademico;
        if (promGen < 60.0f)      estadoAcademico = "RENDIMIENTO ACADÉMICO BAJO";
        else if (promGen < 75.0f) estadoAcademico = "RENDIMIENTO ACADÉMICO MEDIO";
        else if (promGen < 90.0f) estadoAcademico = "BUEN RENDIMIENTO ACADÉMICO";
        else                      estadoAcademico = "RENDIMIENTO ACADÉMICO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE CALIFICACIONES            ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Puntaje total acumulado           : " + sumaGen + " puntos");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por estudiante   : %.2f puntos%n", promGen);
        System.out.println("Nota máxima registrada            : " + maxGen + " puntos");
        System.out.println("Nota mínima registrada            : " + minGen + " puntos");
        System.out.printf("Cuadro de honor (90+ puntos)      : %d (%.2f%%)%n", cuadroHonor, porcHonor);
        System.out.println("Clasificación general             : " + estadoAcademico);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f puntos)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f puntos)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f puntos%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}