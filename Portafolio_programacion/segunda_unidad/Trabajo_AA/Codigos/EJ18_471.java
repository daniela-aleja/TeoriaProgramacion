import java.util.Scanner;
public class EJ18_471 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EJ18_471 programa = new EJ18_471();
        boolean hayDatos = false;
        int numGrupos = 0;
        int totalValidos = 0;
        int totalRechazados = 0;
        int sumaGeneral = 0;
        int maxGeneral = 0;
        int minGeneral = 501;
        int contLargas = 0;
        int mejorGrupo = 0;
        int peorGrupo = 0;
        float maxPromGrupo = 0.0f;
        float minPromGrupo = 501.0f;
        int opcionMenu;
        do {
            System.out.println("--- MENÚ SISTEMA DE TRANSPORTE ---");
            System.out.println("1. Registrar y evaluar nuevos grupos de conductores");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción: ");
            opcionMenu = sc.nextInt();
            switch (opcionMenu) {
                case 1:
                    totalValidos = 0;
                    totalRechazados = 0;
                    sumaGeneral = 0;
                    maxGeneral = 0;
                    minGeneral = 501;
                    contLargas = 0;
                    maxPromGrupo = 0.0f;
                    minPromGrupo = 501.0f;
                    System.out.print("Ingrese la cantidad de grupos de conductores (1 - 30): ");
                    numGrupos = sc.nextInt();
                    while (numGrupos < 1 || numGrupos > 30) {
                        totalRechazados++;
                        System.out.print("Cantidad fuera de rango (1 - 30). Intente nuevamente: ");
                        numGrupos = sc.nextInt();
                    }
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("=== GRUPO DE CONDUCTORES " + g + " ===");
                        int sumaParcial = 0;
                        int maxParcial = 0;
                        int minParcial = 501;
                        int rechGrupo = 0;
                        for (int r = 1; r <= 5; r++) {
                            System.out.print("Ingrese distancia recorrida (1 - 500 km) registro " + r + ": ");
                            int dist = sc.nextInt();
                            while (dist < 1 || dist > 500) {
                                rechGrupo++;
                                totalRechazados++;
                                System.out.print("Distancia fuera de rango (1 - 500 km). Intente nuevamente: ");
                                dist = sc.nextInt();
                            }
                            totalValidos++;
                            sumaParcial += dist;
                            sumaGeneral += dist;
                            if (dist > maxParcial) maxParcial = dist;
                            if (dist < minParcial) minParcial = dist;
                            if (dist > maxGeneral) maxGeneral = dist;
                            if (dist < minGeneral) minGeneral = dist;
                            //Casos especiales anidados
                            if (dist >= 450) {
                                contLargas++;
                                if (r == 1) {
                                    System.out.println("  * RUTA EXTENSA INICIAL en conductor 1 (Bono de Kilometraje)");
                                } else {
                                    System.out.println("  * Condición Especial: ¡Ruta larga de alto recorrido completada!");
                                }
                            }
                            if (dist < 75 && r == 5) {
                                System.out.println("CIERRE CRÍTICO en conductor 5 (Alerta de Bajo Recorrido)");
                            }
                            String categoriaReg = programa.clasificarViaje(dist);
                            System.out.println("Conductor " + r + " = " + dist + " km | Clasificación: " + categoriaReg);
                        }
                        float promParcial = sumaParcial / 5.0f;
                        String clasifGrupo = programa.clasificarGrupo(promParcial);
                        System.out.println("--- INFORME PARCIAL GRUPO " + g + " ---");
                        System.out.println("Válidos: 5 | Rechazados: " + rechGrupo);
                        System.out.println("Distancia total grupo     : " + sumaParcial + " km");
                        System.out.printf("Promedio del grupo        : %.2f km -> %s%n", promParcial, clasifGrupo);
                        System.out.println("Distancia máxima grupo    : " + maxParcial + " km");
                        System.out.println("Distancia mínima grupo    : " + minParcial + " km");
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
                            sumaGeneral, maxGeneral, minGeneral, contLargas,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 2:
                    programa.mostrarInformeGeneral(hayDatos, numGrupos, totalValidos, totalRechazados,
                            sumaGeneral, maxGeneral, minGeneral, contLargas,
                            mejorGrupo, maxPromGrupo, peorGrupo, minPromGrupo);
                    break;
                case 3:
                    System.out.println("Cerrando sistema de transporte de forma segura...");
                    break;

                default:
                    System.out.println("Opción no válida. Seleccione 1, 2 o 3.");
                    break;
            }
        } while (opcionMenu != 3);
        sc.close();
    }
    public String clasificarViaje(int dist) {
        if (dist < 150) {
            if (dist < 75) return "MUY BAJO";
            else           return "BAJO";
        } else {
            int tramo = dist / 150;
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
        if (promedio < 150.0f)      return "GRUPO BAJO";
        else if (promedio < 300.0f) return "GRUPO MEDIO";
        else if (promedio < 450.0f) return "GRUPO ALTO";
        else                        return "GRUPO EXCELENTE";
    }
    public void mostrarInformeGeneral(boolean datosCargados, int totalGrupos, int totalValid,
                                      int totalRechaz, int sumaGen, int maxGen, int minGen,
                                      int rutasLargas, int mejorGrp, float maxPromGrp,
                                      int peorGrp, float minPromGrp) {
        if (!datosCargados) {
            System.out.println("Aviso: Aún no se han procesado viajes para consultar.");
            return;
        }
        int totalIntentos = totalValid + totalRechaz;
        float promGen = (totalValid > 0) ? ((float) sumaGen / totalValid) : 0.0f;
        float porcValid = (totalIntentos > 0) ? ((totalValid * 100.0f) / totalIntentos) : 0.0f;
        float porcLargas = (totalValid > 0) ? ((rutasLargas * 100.0f) / totalValid) : 0.0f;
        String estadoFlota;
        if (promGen < 150.0f)      estadoFlota = "OPERACIÓN DE TRANSPORTE BAJA";
        else if (promGen < 300.0f) estadoFlota = "OPERACIÓN DE TRANSPORTE MEDIA";
        else if (promGen < 450.0f) estadoFlota = "BUENA OPERACIÓN DE TRANSPORTE";
        else                       estadoFlota = "OPERACIÓN DE TRANSPORTE EXCELENTE";
        System.out.println("\n====================================================");
        System.out.println("         INFORME GENERAL DE TRANSPORTE              ");
        System.out.println("====================================================");
        System.out.println("Grupos procesados                 : " + totalGrupos);
        System.out.println("Distancia total recorrida         : " + sumaGen + " km");
        System.out.printf("Registros válidos                 : %d (%.2f%%)%n", totalValid, porcValid);
        System.out.println("Registros rechazados              : " + totalRechaz);
        System.out.printf("Promedio general por viaje        : %.2f km%n", promGen);
        System.out.println("Distancia máxima registrada       : " + maxGen + " km");
        System.out.println("Distancia mínima registrada       : " + minGen + " km");
        System.out.printf("Rutas largas (450+ km)            : %d (%.2f%%)%n", rutasLargas, porcLargas);
        System.out.println("Clasificación general             : " + estadoFlota);
        System.out.println("--- COMPARACIÓN ENTRE GRUPOS ---");
        System.out.printf("Mejor grupo: Grupo %d (Promedio: %.2f km)%n", mejorGrp, maxPromGrp);
        System.out.printf("Menor grupo: Grupo %d (Promedio: %.2f km)%n", peorGrp, minPromGrp);
        System.out.printf("Diferencia entre grupos           : %.2f km%n", (maxPromGrp - minPromGrp));
        System.out.println("====================================================");
    }
}