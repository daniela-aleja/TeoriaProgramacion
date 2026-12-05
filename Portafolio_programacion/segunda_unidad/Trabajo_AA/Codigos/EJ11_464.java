import java.util.Scanner;
public class EJ11_464 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ11_464 programa = new EJ11_464();
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = -1;
        int minGeneral = 101;
        int contExperto = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        float maxPromGrupo = -1.0f;
        float minPromGrupo = 101.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE ADMINISTRACIÓN DE ACADEMIA ---");
            System.out.println("1. Registrar y evaluar nuevos grupos de participantes");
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
                    contExperto = 0;
                    maxPromGrupo = -1.0f;
                    minPromGrupo = 101.0f;
                    System.out.print("Ingrese la cantidad de grupos de participantes (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE PARTICIPANTES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 101;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese nivel alcanzado en puntos (0 - 100) registro " + r + ": ");
                            int nivel = sc.nextInt();
                            while (nivel < 0 || nivel > 100) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Puntaje fuera de rango (0 - 100 puntos). Intente nuevamente: ");
                                nivel = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += nivel;
                            sumaGeneral += nivel;
                            if (nivel > maxParcial) maxParcial = nivel;
                            if (nivel < minParcial) minParcial = nivel;
                            if (nivel > maxGeneral) maxGeneral = nivel;
                            if (nivel < minGeneral) minGeneral = nivel;
                            //Casos especiales anidados
                            if (nivel >= 90) {
                                contExperto++;
                                if (r == 1) {
                                    System.out.println("  * DOMINIO INICIAL DESTACADO en participante 1 (Beca de Mérito)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Nivel experto de aprendizaje alcanzado!");
                                }
                            }
                            if (nivel < 40 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en participante 5 (Alerta de Refuerzo Académico)");
                            }
                            String categoriaReg = programa.clasificarNivel(nivel);
                            System.out.println("Participante " + r + " = " + nivel + " puntos | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Puntaje total grupo       : " + sumaParcial + " puntos");
                        System.out.printf("Promedio del grupo        : %.2f puntos -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Nivel máximo grupo        : " + maxParcial + " puntos");
                        System.out.println("Nivel mínimo grupo        : " + minParcial + " puntos");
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
                            sumaGeneral, maxGeneral, minGeneral, contExperto,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contExperto,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de administración de academia de forma segura...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarNivel(int nivel) {
        if (nivel < 60) {
            if (nivel < 40) return "INICIAL";
            else            return "BÁSICO";
        } else {
            int tramo = nivel / 15;
            switch (tramo) {
                case 4:
                    return "INTERMEDIO";
                case 5:
                    return "AVANZADO";
                default:
                    return "EXPERTO";
            }
        }
    }
    public String clasificarGrupo(float promedio) {
        if (promedio < 60.0f)      return "GRUPO INICIAL";
        else if (promedio < 75.0f) return "GRUPO INTERMEDIO";
        else if (promedio < 90.0f) return "GRUPO AVANZADO";
        else                       return "GRUPO EXPERTO";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int nivelExperto, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado evaluaciones para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcExperto = (totalValid > 0) ? ((nivelExperto * 100.0f) / totalValid) : 0.0f;
        String estadoAcademia;
        if (promGen < 60.0f)      estadoAcademia = "PROGRESO ACADÉMICO INICIAL";
        else if (promGen < 75.0f) estadoAcademia = "PROGRESO ACADÉMICO INTERMEDIO";
        else if (promGen < 90.0f) estadoAcademia = "BUEN PROGRESO DE APRENDIZAJE";
        else                      estadoAcademia = "PROGRESO DE APRENDIZAJE EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("     INFORME GENERAL DE ADMINISTRACIÓN DE ACADEMIA  ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Puntaje total acumulado           : " + sumaGen + " puntos");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por participante : %.2f puntos%n", promGen);
        System.out.println("Nivel máximo alcanzado            : " + maxGen + " puntos");
        System.out.println("Nivel mínimo alcanzado            : " + minGen + " puntos");
        System.out.printf("Nivel experto (90+ puntos)        : %d (%.2f%%)%n", nivelExperto, porcExperto);
        System.out.println("Clasificación general             : " + estadoAcademia);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f puntos)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f puntos)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f puntos%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}