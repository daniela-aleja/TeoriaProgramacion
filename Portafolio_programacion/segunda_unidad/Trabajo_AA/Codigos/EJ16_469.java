import java.util.Scanner;
public class EJ16_469 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ16_469 programa = new EJ16_469();
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = -1;
        int minGeneral = 10001;
        int contVip = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        float maxPromGrupo = -1.0f;
        float minPromGrupo = 10001.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA BANCARIO ---");
            System.out.println("1. Registrar y validar nuevos grupos de clientes");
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
                    minGeneral = 10001;
                    contVip = 0;
                    maxPromGrupo = -1.0f;
                    minPromGrupo = 10001.0f;
                    System.out.print("Ingrese la cantidad de grupos de clientes (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE CLIENTES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 10001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese saldo en dólares ($0 - $10000) registro " + r + ": ");
                            int saldo = sc.nextInt();
                            while (saldo < 0 || saldo > 10000) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Saldo fuera de rango ($0 - $10000). Intente nuevamente: ");
                                saldo = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += saldo;
                            sumaGeneral += saldo;
                            if (saldo > maxParcial) maxParcial = saldo;
                            if (saldo < minParcial) minParcial = saldo;
                            if (saldo > maxGeneral) maxGeneral = saldo;
                            if (saldo < minGeneral) minGeneral = saldo;
                            //Casos especiales anidados
                            if (saldo >= 9000) {
                                contVip++;
                                if (r == 1) {
                                    System.out.println("  * DEPÓSITO INICIAL PREFERENTE en cliente 1 (Bono de Apertura VIP)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Cuenta de alto patrimonio registrada!");
                                }
                            }
                            if (saldo < 1000 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en cliente 5 (Alerta de Saldo Mínimo)");
                            }
                            String categoriaReg = programa.clasificarSaldo(saldo);
                            System.out.println("Cliente " + r + " = $" + saldo + " | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Capital total grupo       : $" + sumaParcial);
                        System.out.printf("Promedio del grupo        : $%.2f -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Saldo máximo grupo        : $" + maxParcial);
                        System.out.println("Saldo mínimo grupo        : $" + minParcial);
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
                            sumaGeneral, maxGeneral, minGeneral, contVip,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contVip,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema bancario de forma segura...");
                    break;
                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarSaldo(int saldo) {
        if (saldo < 3000) {
            if (saldo < 1000) return "MUY BAJO";
            else              return "BAJO";
        } else {
            int tramo = saldo / 3000;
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
        if (promedio < 3000.0f)      return "GRUPO BAJO";
        else if (promedio < 6000.0f) return "GRUPO MEDIO";
        else if (promedio < 9000.0f) return "GRUPO ALTO";
        else                         return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int cuentasVip, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado transacciones para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcVip = (totalValid > 0) ? ((cuentasVip * 100.0f) / totalValid) : 0.0f;
        String estadoBanco;
        if (promGen < 3000.0f)      estadoBanco = "CARTERA BANCARIA CON LIQUIDEZ BAJA";
        else if (promGen < 6000.0f) estadoBanco = "CARTERA BANCARIA CON LIQUIDEZ MEDIA";
        else if (promGen < 9000.0f) estadoBanco = "CARTERA BANCARIA CON BUENA LIQUIDEZ";
        else                        estadoBanco = "CARTERA BANCARIA CON LIQUIDEZ EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("         INFORME GENERAL DEL SISTEMA BANCARIO       ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Capital total acumulado           : $" + sumaGen);
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por cliente      : $%.2f%n", promGen);
        System.out.println("Saldo máximo registrado           : $" + maxGen);
        System.out.println("Saldo mínimo registrado           : $" + minGen);
        System.out.printf("Cuentas VIP ($9000+)              : %d (%.2f%%)%n", cuentasVip, porcVip);
        System.out.println("Clasificación general             : " + estadoBanco);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: $%.2f)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: $%.2f)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : $%.2f%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}