import java.util.Scanner;
public class EJ16_469 {
    private static int contadorRechazados = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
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
        double maxPromGrupo = -1.0;
        double minPromGrupo = 10001.0;
        int opcionMenu;
        do {
            System.out.println("\n--- MENÚ SISTEMA BANCARIO ---");
            System.out.println("1. Registrar y validar nuevos grupos de clientes");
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
                    minGeneral = 10001;
                    contVip = 0;
                    maxPromGrupo = -1.0;
                    minPromGrupo = 10001.0;
                    contadorRechazados = 0;
                    numGrupos = validarRango(scanner, "Ingrese la cantidad de grupos de clientes (1 - 30): ", 1, 30);
                    totalRechazados += contadorRechazados;
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n=== GRUPO DE CLIENTES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = -1;
                        int minParcial = 10001;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            contadorRechazados = 0;
                            int saldo = validarRango(scanner, "Ingrese saldo disponible ($0 - $10000) registro " + r + ": ", 0, 10000);
                            rechGrupo += contadorRechazados;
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
                                    System.out.println("  * APERTURA PREFERENCIAL en cliente 1 (Cuenta VIP)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Cliente califica para Cuenta VIP!");
                                }
                            }
                            if (saldo < 1000 && r == 5) {
                                System.out.println("  ! CIERRE CRÍTICO en cliente 5 (Alerta de Liquidez)");
                            }
                            String categoriaReg = clasificarSaldo(saldo);
                            System.out.println("Cliente " + r + " = $" + saldo + " | Clasificación: " + categoriaReg);
                        }
                        totalRechazados += rechGrupo;
                        double promParcial = sumaParcial / 5.0;
                        String clasifGrupo = clasificarGrupo(promParcial);
                        System.out.println("\n--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Capital total grupo    : $" + sumaParcial);
                        System.out.printf("Promedio del grupo     : $%.2f -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Saldo máximo del grupo : $" + maxParcial);
                        System.out.println("Saldo mínimo del grupo : $" + minParcial);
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
                            sumaGeneral, maxGeneral, minGeneral, contVip,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contVip,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema bancario de forma segura...");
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
            System.out.print("Error: Saldo fuera de rango ($" + min + " - $" + max + "). Intente nuevamente: ");
        }
    }
    public static String clasificarSaldo(int saldo) {
        if (saldo < 3000) {
            if (saldo < 1000) return "MUY BAJO";
            else              return "BAJO";
        } else {
            int tramo = saldo / 3000;
            switch (tramo) {
                case 1:  return "MEDIO";
                case 2:  return "ALTO";
                default: return "EXCELENTE";
            }
        }
    }
    public static String clasificarGrupo(double promedio) {
        if (promedio < 3000)      return "GRUPO BAJO";
        else if (promedio < 6000) return "GRUPO MEDIO";
        else if (promedio < 9000) return "GRUPO ALTO";
        else                      return "GRUPO EXCELENTE";
    }
    public static void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                             int totalRechaz, int sumaGen, int maxGen, int minGen,
                                             int cuentasVip, int mejorGrp, double maxPromGrp,
                                             int peorGrp, double minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado transacciones para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        double promGen = (totalValid > 0) ? ((double) sumaGen / totalValid) : 0.0;
        double porcValid = (totalIntentos > 0) ? ((totalValid * 100.0) / totalIntentos) : 0.0;
        double porcVip = (totalValid > 0) ? ((cuentasVip * 100.0) / totalValid) : 0.0;
        String estadoBancario;
        if (promGen < 3000)      estadoBancario = "CARTERA FINANCIERA BAJA";
        else if (promGen < 6000) estadoBancario = "CARTERA FINANCIERA MEDIA";
        else if (promGen < 9000) estadoBancario = "BUENA CARTERA FINANCIERA";
        else                     estadoBancario = "CARTERA FINANCIERA EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("         INFORME GENERAL SISTEMA BANCARIO           ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Capital total administrado        : $" + sumaGen);
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general de saldo         : $%.2f%n", promGen);
        System.out.println("Saldo máximo registrado           : $" + maxGen);
        System.out.println("Saldo mínimo registrado           : $" + minGen);
        System.out.printf("Cuentas VIP ($9000+)              : %d (%.2f%%)%n", cuentasVip, porcVip);
        System.out.println("Clasificación general             : " + estadoBancario);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: $%.2f)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: $%.2f)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : $%.2f%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}