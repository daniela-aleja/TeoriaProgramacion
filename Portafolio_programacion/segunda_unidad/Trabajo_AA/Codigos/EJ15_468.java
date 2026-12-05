import java.util.Scanner;
public class EJ15_468 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ15_468 programa = new EJ15_468();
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
        float maxPromGrupo = -1.0f;
        float minPromGrupo = 1001.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE ADMINISTRACIÓN DE INVENTARIO ---");
            System.out.println("1. Registrar y evaluar nuevos grupos de productos");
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
                    minGeneral = 1001;
                    contSobreStock = 0;
                    maxPromGrupo = -1.0f;
                    minPromGrupo = 1001.0f;
                    System.out.print("Ingrese la cantidad de grupos de productos (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE PRODUCTOS " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 1001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese stock disponible (0 - 1000 unidades) registro " + r + ": ");
                            int stock = sc.nextInt();
                            while (stock < 0 || stock > 1000) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Stock fuera de rango (0 - 1000 unidades). Intente nuevamente: ");
                                stock = sc.nextInt();
                            }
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
                                    System.out.println("  * EXCEDENTE INICIAL en producto 1 (Asignar Bodega Auxiliar)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Nivel de sobrestock detectado!");
                                }
                            }
                            if (stock < 100 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en producto 5 (Alerta de Reposición Urgente)");
                            }
                            String categoriaReg = programa.clasificarStock(stock);
                            System.out.println("Producto " + r + " = " + stock + " unidades | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Stock total grupo         : " + sumaParcial + " unidades");
                        System.out.printf("Promedio del grupo        : %.2f unidades -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Stock máximo grupo        : " + maxParcial + " unidades");
                        System.out.println("Stock mínimo grupo        : " + minParcial + " unidades");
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
                            sumaGeneral, maxGeneral, minGeneral, contSobreStock,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contSobreStock,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de administración de inventario de forma segura...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarStock(int stock) {
        if (stock < 300) {
            if (stock < 100) return "MUY BAJO";
            else              return "BAJO";
        } else {
            int tramo = stock / 300;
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
        if (promedio < 300.0f)      return "GRUPO BAJO";
        else if (promedio < 600.0f) return "GRUPO MEDIO";
        else if (promedio < 900.0f) return "GRUPO ALTO";
        else                        return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int sobreStock, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado registros de inventario para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcSobreStock = (totalValid > 0) ? ((sobreStock * 100.0f) / totalValid) : 0.0f;
        String estadoBodega;
        if (promGen < 300.0f)      estadoBodega = "INVENTARIO CON ABASTECIMIENTO BAJO";
        else if (promGen < 600.0f) estadoBodega = "INVENTARIO CON ABASTECIMIENTO MEDIO";
        else if (promGen < 900.0f) estadoBodega = "INVENTARIO CON BUEN ABASTECIMIENTO";
        else                       estadoBodega = "INVENTARIO CON ABASTECIMIENTO EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("       INFORME GENERAL DE ADMINISTRACIÓN DE STOCK   ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Existencias totales acumuladas    : " + sumaGen + " unidades");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por producto     : %.2f unidades%n", promGen);
        System.out.println("Stock máximo registrado           : " + maxGen + " unidades");
        System.out.println("Stock mínimo registrado           : " + minGen + " unidades");
        System.out.printf("Sobrestock (900+ unidades)        : %d (%.2f%%)%n", sobreStock, porcSobreStock);
        System.out.println("Clasificación general             : " + estadoBodega);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f unidades)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f unidades)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f unidades%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}