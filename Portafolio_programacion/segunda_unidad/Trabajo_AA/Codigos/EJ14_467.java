import java.util.Scanner;
public class EJ14_467 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ14_467 programa = new EJ14_467();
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
        float maxPromGrupo = 99.0f;
        float minPromGrupo = 5001.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE CONTROL DE VENTAS COMERCIALES ---");
            System.out.println("1. Registrar y evaluar nuevos grupos de vendedores");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción: ");
            opcionMenu = sc.nextInt();
            switch (opcionMenu) {
                case 1:
                    totalValidos = 0;
                    totalRechazados = 0;
                    sumaGeneral = 0;
                    maxGeneral = 99;
                    minGeneral = 5001;
                    contEstrella = 0;
                    maxPromGrupo = 99.0f;
                    minPromGrupo = 5001.0f;
                    System.out.print("Ingrese la cantidad de grupos de vendedores (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE VENDEDORES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = 99;
                        int minParcial = 5001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese total vendido en dólares ($100 - $5000) registro " + r + ": ");
                            int venta = sc.nextInt();
                            while (venta < 100 || venta > 5000) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Monto fuera de rango ($100 - $5000). Intente nuevamente: ");
                                venta = sc.nextInt();
                            }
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
                                    System.out.println("  * APERTURA ESTRELLA en vendedor 1 (Bono de Arranque Comercial)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Meta de venta estrella alcanzada!");
                                }
                            }
                            if (venta < 500 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en vendedor 5 (Alerta de Baja Facturación)");
                            }
                            String categoriaReg = programa.clasificarVenta(venta);
                            System.out.println("Vendedor " + r + " = $" + venta + " | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total vendido grupo       : $" + sumaParcial);
                        System.out.printf("Promedio del grupo        : $%.2f -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Venta máxima grupo        : $" + maxParcial);
                        System.out.println("Venta mínima grupo        : $" + minParcial);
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
                            sumaGeneral, maxGeneral, minGeneral, contEstrella,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contEstrella,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de control de ventas de forma segura...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarVenta(int venta) {
        if (venta < 1500) {
            if (venta < 500) return "MUY BAJO";
            else              return "BAJO";
        } else {
            int tramo = venta / 1500;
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
        if (promedio < 1500.0f)      return "GRUPO BAJO";
        else if (promedio < 3000.0f) return "GRUPO MEDIO";
        else if (promedio < 4500.0f) return "GRUPO ALTO";
        else                         return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int ventasEstrella, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado ventas para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcEstrella = (totalValid > 0) ? ((ventasEstrella * 100.0f) / totalValid) : 0.0f;
        String estadoComercial;
        if (promGen < 1500.0f)      estadoComercial = "RENDIMIENTO COMERCIAL BAJO";
        else if (promGen < 3000.0f) estadoComercial = "RENDIMIENTO COMERCIAL MEDIO";
        else if (promGen < 4500.0f) estadoComercial = "BUEN RENDIMIENTO COMERCIAL";
        else                        estadoComercial = "RENDIMIENTO COMERCIAL EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE VENTAS COMERCIALES        ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Total vendido acumulado           : $" + sumaGen);
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por vendedor     : $%.2f%n", promGen);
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