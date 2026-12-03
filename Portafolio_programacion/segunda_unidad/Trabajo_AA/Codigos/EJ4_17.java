import java.util.Scanner;

public class EJ4_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 5000;
            int contExcelente = 0, contBueno = 0, contRegular = 0, contInsuficiente = 0;
            int cumplen = 0, noCumplen = 0;
            System.out.print("Cantidad de vendedores a procesar: ");
            int numVendedores = sc.nextInt();
            while (numVendedores < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numVendedores = sc.nextInt();
            }
            for (int p = 1; p <= numVendedores; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 5000;
                System.out.println("\nVendedor " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - total vendido en dólares (100-5000): ");
                    int venta = sc.nextInt();
                    while (venta < 100 || venta > 5000) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 100 y 5000. Ingrese nuevamente: ");
                        venta = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += venta;
                    //Condiciones simples
                    if (venta > mayorGrupo) {
                        mayorGrupo = venta;
                    }
                    if (venta < menorGrupo) {
                        menorGrupo = venta;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (venta / 1000) {
                        case 5:
                        case 4:
                            clasificacion = "Excelente";
                            contExcelente++;
                            break;
                        case 3:
                            clasificacion = "Bueno";
                            contBueno++;
                            break;
                        case 2:
                            clasificacion = "Regular";
                            contRegular++;
                            break;
                        default:
                            clasificacion = "Insuficiente";
                            contInsuficiente++;
                            break;
                    }
                    //Condición doble
                    if (venta >= 2000) {
                        cumplen++;
                    } else {
                        noCumplen++;
                    }
                    //Condición anidada
                    String observacion;
                    if (venta >= 2000) {
                        if (venta == 5000) {
                            observacion = "Venta máxima alcanzada";
                        } else if (venta >= 4000) {
                            observacion = "Sobresaliente";
                        } else {
                            observacion = "Cumple la meta";
                        }
                    } else {
                        if (venta < 500) {
                            observacion = "Requiere refuerzo urgente";
                        } else {
                            observacion = "Cerca de la meta";
                        }
                    }
                    System.out.println(venta + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Vendedor " + p + ": suma = " + sumaGrupo
                        + ", promedio = " + promedioGrupo
                        + ", mayor = " + mayorGrupo
                        + ", menor = " + menorGrupo);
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
            if (promedio >= 4000) {
                clasificacionFinal = "Excelente";
            } else if (promedio >= 3000) {
                clasificacionFinal = "Bueno";
            } else if (promedio >= 2000) {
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