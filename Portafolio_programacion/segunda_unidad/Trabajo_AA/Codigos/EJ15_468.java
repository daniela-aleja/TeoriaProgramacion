import java.util.Scanner;
public class EJ15_468 {
    private static int contadorRechazados = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = -1;
        int minGeneral = 1001;
        int contSobreStock = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        double maxPromGrupo = -1.0;
        double minPromGrupo = 1001.0;
        int opcionMenu;
        do {
            System.out.println("\n--- MENÚ SISTEMA DE ADMINISTRACIÓN DE INVENTARIO ---");
            System.out.println("1. Registrar y controlar nuevos grupos de productos");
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
                    minGeneral = 1001;
                    contSobreStock = 0;
                    maxPromGrupo = -1.0;
                    minPromGrupo = 1001.0;
                    contadorRechazados = 0;
                    numGrupos = validarRango(scanner, "Ingrese la cantidad de grupos de productos (1 - 30): ", 1, 30);
                    totalRechazados += contadorRechazados;
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n=== GRUPO DE PRODUCTOS " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 1001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            contadorRechazados = 0;
                            int stock = validarRango(scanner, "Ingrese stock disponible (0 - 1000 uds.) registro " + r + ": ", 0, 1000);
                            rechGrupo += contadorRechazados;
                            totalValidos++;
                            sumaParcial += stock;
                            sumaGeneral += stock;
                            if (stock > maxParcial) maxParcial = stock;
                            if (stock < minParcial) minParcial = stock;
                            if (stock > maxGeneral) maxGeneral = stock;
                            if (stock < minGeneral) minGeneral = stock;
                            //Casos especiales anidados
                            if (stock >= 900) {
                                contSobreStock++;
                                if (r == 1) {
                                    System.out.println("  * ALTA DISPONIBILIDAD INICIAL en producto 1 (Sobrestock)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Nivel de sobrestock alcanzado!");
                                }
                            }
                            if (stock < 100 && r == 5) {
                                System.out.println("  ! QUIEBRE CRÍTICO en producto 5 (Alerta de Reposición)");
                            }
                            String categoriaReg = clasificarStock(stock);
                            System.out.println("Producto " + r + " = " + stock + " uds. | Clasificación: " + categoriaReg);
                        }
                        totalRechazados += rechGrupo;
                        double promParcial = sumaParcial / 5.0;
                        String clasifGrupo = clasificarGrupo(promParcial);
                        System.out.println("\n--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Total unidades grupo   : " + sumaParcial + " uds.");
                        System.out.printf("Promedio del grupo     : %.2f uds. -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Stock máximo del grupo : " + maxParcial + " uds.");
                        System.out.println("Stock mínimo del grupo : " + minParcial + " uds.");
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
                            sumaGeneral, maxGeneral, minGeneral, contSobreStock,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contSobreStock,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de administración de inventario...");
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
            System.out.print("Error: Stock fuera de rango (" + min + " - " + max + " uds.). Intente nuevamente: ");
        }
    }
    public static String clasificarStock(int stock) {
        if (stock < 300) {
            if (stock < 100) return "MUY BAJO";
            else             return "BAJO";
        } else {
            int tramo = stock / 300;
            switch (tramo) {
                case 1:  return "MEDIO";
                case 2:  return "ALTO";
                default: return "EXCELENTE";
            }
        }
    }
   public static String clasificarGrupo(double promedio) {
        if (promedio < 300)      return "GRUPO BAJO";
        else if (promedio < 600) return "GRUPO MEDIO";
        else if (promedio < 900) return "GRUPO ALTO";
        else                     return "GRUPO EXCELENTE";
    }
    public static void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                             int totalRechaz, int sumaGen, int maxGen, int minGen,
                                             int sobreStock, int mejorGrp, double maxPromGrp,
                                             int peorGrp, double minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado existencias para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        double promGen = (totalValid > 0) ? ((double) sumaGen / totalValid) : 0.0;
        double porcValid = (totalIntentos > 0) ? ((totalValid * 100.0) / totalIntentos) : 0.0;
        double porcSobreStock = (totalValid > 0) ? ((sobreStock * 100.0) / totalValid) : 0.0;
        String estadoInventario;
        if (promGen < 300)      estadoInventario = "INVENTARIO CON ABASTECIMIENTO BAJO";
        else if (promGen < 600) estadoInventario = "INVENTARIO CON ABASTECIMIENTO MEDIO";
        else if (promGen < 900) estadoInventario = "INVENTARIO CON BUEN ABASTECIMIENTO";
        else                    estadoInventario = "INVENTARIO CON ABASTECIMIENTO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("         INFORME GENERAL DE INVENTARIO              ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Total unidades en inventario      : " + sumaGen + " uds.");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general de stock         : %.2f uds.%n", promGen);
        System.out.println("Stock máximo registrado           : " + maxGen + " uds.");
        System.out.println("Stock mínimo registrado           : " + minGen + " uds.");
        System.out.printf("Sobrestock (900+ uds.)            : %d (%.2f%%)%n", sobreStock, porcSobreStock);
        System.out.println("Clasificación general             : " + estadoInventario);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f uds.)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f uds.)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f uds.%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}