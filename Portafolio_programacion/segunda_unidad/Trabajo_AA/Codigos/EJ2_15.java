import java.util.Scanner;

public class EJ2_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 500;
            int contExcelente = 0, contBueno = 0, contRegular = 0, contInsuficiente = 0;
            int cumplen = 0, noCumplen = 0;
            System.out.print("Cantidad de repartidores a procesar: ");
            int numRepartidores = sc.nextInt();
            while (numRepartidores < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numRepartidores = sc.nextInt();
            }
            for (int p = 1; p <= numRepartidores; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 500;
                System.out.println("\nRepartidor " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - entregas realizadas en paquetes (0-500): ");
                    int entregas = sc.nextInt();
                    while (entregas < 0 || entregas > 500) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 0 y 500. Ingrese nuevamente: ");
                        entregas = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += entregas;
                    //Condiciones simples
                    if (entregas > mayorGrupo) {
                        mayorGrupo = entregas;
                    }
                    if (entregas < menorGrupo) {
                        menorGrupo = entregas;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (entregas / 50) {
                        case 10:
                        case 9:
                            clasificacion = "Excelente";
                            contExcelente++;
                            break;
                        case 8:
                        case 7:
                            clasificacion = "Bueno";
                            contBueno++;
                            break;
                        case 6:
                        case 5:
                            clasificacion = "Regular";
                            contRegular++;
                            break;
                        default:
                            clasificacion = "Insuficiente";
                            contInsuficiente++;
                            break;
                    }
                    //Condición doble
                    if (entregas >= 250) {
                        cumplen++;
                    } else {
                        noCumplen++;
                    }
                    //Condición anidada
                    String observacion;
                    if (entregas >= 250) {
                        if (entregas == 500) {
                            observacion = "Meta máxima alcanzada";
                        } else if (entregas >= 450) {
                            observacion = "Sobresaliente";
                        } else {
                            observacion = "Cumple la meta";
                        }
                    } else {
                        if (entregas < 150) {
                            observacion = "Requiere refuerzo urgente";
                        } else {
                            observacion = "Cerca de la meta";
                        }
                    }
                    System.out.println(entregas + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Repartidor " + p + ": suma = " + sumaGrupo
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
            if (promedio >= 450) {
                clasificacionFinal = "Excelente";
            } else if (promedio >= 350) {
                clasificacionFinal = "Bueno";
            } else if (promedio >= 250) {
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