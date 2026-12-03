import java.util.Scanner;
public class EJ14_467 {
    private static int contadorRechazados = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = 99;
        int minGeneral = 5001;
        int contEstrella = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        double maxPromGrupo = 99.0;
        double minPromGrupo = 5001.0;
        int opcionMenu;
        do {
            System.out.println("\n--- MENÚ SISTEMA DE CONTROL DE VENTAS COMERCIALES ---");
            System.out.println("1. Registrar y analizar nuevos grupos de ventas");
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
                    maxGeneral = 99;
                    minGeneral = 5001;
                    contEstrella = 0;
                    maxPromGrupo = 99.0;
                    minPromGrupo = 5001.0;
                    contadorRechazados = 0;
                    numGrupos = validarRango(scanner, "Ingrese la cantidad de grupos de vendedores (1 - 30): ", 1, 30);
                    totalRechazados += contadorRechazados;
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n=== GRUPO DE VENDEDORES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = 99;
                        int minParcial = 5001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            contadorRechazados = 0;
                            int venta = validarRango(scanner, "Ingrese total vendido ($100 - $5000) registro " + r + ": ", 100, 5000);
                            rechGrupo += contadorRechazados;
                            totalValidos++;
                            sumaParcial += venta;
                            sumaGeneral += venta;
                            if (venta > maxParcial) maxParcial = venta;
                            if (venta < minParcial) minParcial = venta;
                            if (venta > maxGeneral) maxGeneral = venta;
                            if (venta < minGeneral) minGeneral = venta;
                            //Casos especiales anidados
                            if (venta >= 4500) {
                                contEstrella++;
                                if (r == 1) {
                                    System.out.println("  * ARRANQUE ESTRELLA en vendedor 1 (Bono Comercial)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Meta comercial extraordinaria alcanzada!");
                                }
                            }
                            if (venta < 600 && r == 5) {
                                System.out.println("  ! CIERRE CRÍTICO en vendedor 5 (Alerta Comercial)");
                            }
                            String categoriaReg = clasificarVenta(venta);
                            System.out.println("Vendedor " + r + " = $" + venta + " | Clasificación: " + categoriaReg);
                        }
                        totalRechazados += rechGrupo;
                        double promParcial = sumaParcial / 5.0;
                        String clasifGrupo = clasificarGrupo(promParcial);
                        System.out.println("\n--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total vendido grupo    : $" + sumaParcial);
                        System.out.printf("Promedio del grupo     : $%.2f -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Venta máxima del grupo : $" + maxParcial);
                        System.out.println("Venta mínima del grupo : $" + minParcial);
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
                            sumaGeneral, maxGeneral, minGeneral, contEstrella,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contEstrella,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de control de ventas comerciales...");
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
            System.out.print("Error: Monto fuera de rango ($" + min + " - $" + max + "). Intente nuevamente: ");
        }
    }
    public static String clasificarVenta(int venta) {
        if (venta < 1500) {
            if (venta < 600) return "MUY BAJO";
            else             return "BAJO";
        } else {
            int tramo = venta / 1500;
            switch (tramo) {
                case 1:  return "MEDIO";
                case 2:  return "ALTO";
                default: return "EXCELENTE";
            }
        }
    }
    public static String clasificarGrupo(double promedio) {
        if (promedio < 1500)      return "GRUPO BAJO";
        else if (promedio < 3000) return "GRUPO MEDIO";
        else if (promedio < 4500) return "GRUPO ALTO";
        else                      return "GRUPO EXCELENTE";
    }
    public static void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                             int totalRechaz, int sumaGen, int maxGen, int minGen,
                                             int ventasEstrella, int mejorGrp, double maxPromGrp,
                                             int peorGrp, double minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado ventas para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        double promGen = (totalValid > 0) ? ((double) sumaGen / totalValid) : 0.0;
        double porcValid = (totalIntentos > 0) ? ((totalValid * 100.0) / totalIntentos) : 0.0;
        double porcEstrella = (totalValid > 0) ? ((ventasEstrella * 100.0) / totalValid) : 0.0;
        String estadoComercial;
        if (promGen < 1500)      estadoComercial = "RENDIMIENTO COMERCIAL BAJO";
        else if (promGen < 3000) estadoComercial = "RENDIMIENTO COMERCIAL MEDIO";
        else if (promGen < 4500) estadoComercial = "BUEN RENDIMIENTO COMERCIAL";
        else                     estadoComercial = "RENDIMIENTO COMERCIAL EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE VENTAS COMERCIALES        ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Total vendido acumulado           : $" + sumaGen);
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por venta        : $%.2f%n", promGen);
        System.out.println("Venta máxima registrada           : $" + maxGen);
        System.out.println("Venta mínima registrada           : $" + minGen);
        System.out.printf("Ventas estrella ($4500+)          : %d (%.2f%%)%n", ventasEstrella, porcEstrella);
        System.out.println("Clasificación general             : " + estadoComercial);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: $%.2f)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: $%.2f)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : $%.2f%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}