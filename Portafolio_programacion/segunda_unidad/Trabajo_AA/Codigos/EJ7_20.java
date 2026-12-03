import java.util.Scanner;
public class EJ7_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 2000;
            int contExcelente = 0, contBueno = 0, contRegular = 0, contInsuficiente = 0;
            int cumplen = 0, noCumplen = 0;
            System.out.print("Cantidad de operarios a procesar: ");
            int numOperarios = sc.nextInt();
            while (numOperarios < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numOperarios = sc.nextInt();
            }
            for (int p = 1; p <= numOperarios; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 2000;
                System.out.println("\nOperario " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - producción en unidades (10-2000): ");
                    int produccion = sc.nextInt();
                    while (produccion < 10 || produccion > 2000) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 10 y 2000. Ingrese nuevamente: ");
                        produccion = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += produccion;
                    //Condiciones simples
                    if (produccion > mayorGrupo) {
                        mayorGrupo = produccion;
                    }
                    if (produccion < menorGrupo) {
                        menorGrupo = produccion;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (produccion / 500) {
                        case 4:
                        case 3:
                            clasificacion = "Excelente";
                            contExcelente++;
                            break;
                        case 2:
                            clasificacion = "Bueno";
                            contBueno++;
                            break;
                        case 1:
                            clasificacion = "Regular";
                            contRegular++;
                            break;
                        default:
                            clasificacion = "Insuficiente";
                            contInsuficiente++;
                            break;
                    }
                    //Condición doble
                    if (produccion >= 750) {
                        cumplen++;
                    } else {
                        noCumplen++;
                    }
                    //Condición anidada
                    String observacion;
                    if (produccion >= 750) {
                        if (produccion == 2000) {
                            observacion = "Capacidad máxima alcanzada";
                        } else if (produccion >= 1500) {
                            observacion = "Producción sobresaliente";
                        } else {
                            observacion = "Cumple la meta";
                        }
                    } else {
                        if (produccion < 100) {
                            observacion = "Requiere revisión urgente";
                        } else {
                            observacion = "Por debajo de la meta";
                        }
                    }
                    System.out.println(produccion + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Operario " + p + ": suma = " + sumaGrupo
                        + ", promedio = " + promedioGrupo
                        + ", mayor = " + mayorGrupo
                        + ", menor = " + menorGrupo);
                //Acumulación
                suma += sumaGrupo;
                if (mayorGrupo > mayor) {
                    mayor = mayorGrupo;
                }
                if (menorGrupo < menor) {
                    menor = menorGrupo;
                }
            }
            int totalProcesado = validos + rechazados;
            double promedio = (double) suma / validos;
            String clasificacionFinal;
            if (promedio >= 1500) {
                clasificacionFinal = "Excelente";
            } else if (promedio >= 1000) {
                clasificacionFinal = "Bueno";
            } else if (promedio >= 500) {
                clasificacionFinal = "Regular";
            } else {
                clasificacionFinal = "Insuficiente";
            }
            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);
            System.out.println("Excelente: " + contExcelente);
            System.out.println("Bueno: " + contBueno);
            System.out.println("Regular: " + contRegular);
            System.out.println("Insuficiente: " + contInsuficiente);
            System.out.println("Cumplen la meta: " + cumplen);
            System.out.println("No cumplen la meta: " + noCumplen);
            System.out.println("Clasificación final: " + clasificacionFinal);
            System.out.print("\n¿Desea repetir la operación? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}