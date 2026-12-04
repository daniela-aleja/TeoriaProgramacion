import java.util.Scanner;
public class EJ19_472 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ19_472 programa = new EJ19_472();
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = -1;
        int minGeneral = 31;
        int contIntensivos = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        float maxPromGrupo = -1.0f;
        float minPromGrupo = 31.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE GESTIÓN DE BIBLIOTECA ---");
            System.out.println("1. Registrar y controlar nuevos grupos de lectores");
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
                    minGeneral = 31;
                    contIntensivos = 0;
                    maxPromGrupo = -1.0f;
                    minPromGrupo = 31.0f;
                    System.out.print("Ingrese la cantidad de grupos de lectores (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE LECTORES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 31;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese libros prestados (0 - 30 libros) registro " + r + ": ");
                            int libros = sc.nextInt();
                            while (libros < 0 || libros > 30) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Cantidad fuera de rango (0 - 30 libros). Intente nuevamente: ");
                                libros = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += libros;
                            sumaGeneral += libros;
                            if (libros > maxParcial) maxParcial = libros;
                            if (libros < minParcial) minParcial = libros;
                            if (libros > maxGeneral) maxGeneral = libros;
                            if (libros < minGeneral) minGeneral = libros;
                            //Casos especiales anidados
                            if (libros >= 27) {
                                contIntensivos++;
                                if (r == 1) {
                                    System.out.println("  * LECTURA INICIAL DESTACADA en lector 1 (Membresía Preferente)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Lector intensivo registrado!");
                                }
                            }
                            if (libros < 4 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en lector 5 (Alerta de Baja Lectura)");
                            }
                            String categoriaReg = programa.clasificarPrestamo(libros);
                            System.out.println("Lector " + r + " = " + libros + " libros | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total libros grupo        : " + sumaParcial + " libros");
                        System.out.printf("Promedio del grupo        : %.2f libros -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Préstamo máximo grupo     : " + maxParcial + " libros");
                        System.out.println("Préstamo mínimo grupo     : " + minParcial + " libros");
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
                            sumaGeneral, maxGeneral, minGeneral, contIntensivos,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contIntensivos,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de gestión de biblioteca...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarPrestamo(int libros) {
        if (libros < 9) {
            if (libros < 4) return "MUY BAJO";
            else            return "BAJO";
        } else {
            int tramo = libros / 9;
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
        if (promedio < 9.0f)       return "GRUPO BAJO";
        else if (promedio < 18.0f) return "GRUPO MEDIO";
        else if (promedio < 27.0f) return "GRUPO ALTO";
        else                       return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int lectoresIntensivos, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado préstamos para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcIntensivos = (totalValid > 0) ? ((lectoresIntensivos * 100.0f) / totalValid) : 0.0f;

        String estadoBiblioteca;
        if (promGen < 9.0f)       estadoBiblioteca = "BIBLIOTECA CON CIRCULACIÓN BAJA";
        else if (promGen < 18.0f) estadoBiblioteca = "BIBLIOTECA CON CIRCULACIÓN MEDIA";
        else if (promGen < 27.0f) estadoBiblioteca = "BIBLIOTECA CON BUENA CIRCULACIÓN";
        else                      estadoBiblioteca = "BIBLIOTECA CON CIRCULACIÓN EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("         INFORME GENERAL DE LA BIBLIOTECA           ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Total libros prestados            : " + sumaGen + " libros");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por lector       : %.2f libros%n", promGen);
        System.out.println("Préstamo máximo registrado        : " + maxGen + " libros");
        System.out.println("Préstamo mínimo registrado        : " + minGen + " libros");
        System.out.printf("Lectores intensivos (27+ libros)  : %d (%.2f%%)%n", lectoresIntensivos, porcIntensivos);
        System.out.println("Clasificación general             : " + estadoBiblioteca);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f libros)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f libros)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f libros%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}