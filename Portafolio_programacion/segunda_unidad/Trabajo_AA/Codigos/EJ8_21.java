import java.util.Scanner;
public class EJ8_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 500;
            int contCorta = 0, contMedia = 0, contLarga = 0, contMuyLarga = 0;
            int cumplen = 0, noCumplen = 0;
            System.out.print("Cantidad de conductores a procesar: ");
            int numConductores = sc.nextInt();
            while (numConductores < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numConductores = sc.nextInt();
            }
            for (int p = 1; p <= numConductores; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 500;
                System.out.println("\nConductor " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - distancia recorrida en kilómetros (1-500): ");
                    int distancia = sc.nextInt();
                    while (distancia < 1 || distancia > 500) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 1 y 500. Ingrese nuevamente: ");
                        distancia = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += distancia;
                    //Condiciones simples
                    if (distancia > mayorGrupo) {
                        mayorGrupo = distancia;
                    }
                    if (distancia < menorGrupo) {
                        menorGrupo = distancia;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (distancia / 125) {
                        case 4:
                        case 3:
                            clasificacion = "Muy larga";
                            contMuyLarga++;
                            break;
                        case 2:
                            clasificacion = "Larga";
                            contLarga++;
                            break;
                        case 1:
                            clasificacion = "Media";
                            contMedia++;
                            break;
                        default:
                            clasificacion = "Corta";
                            contCorta++;
                            break;
                    }
                    //Condición doble
                    if (distancia >= 200) {
                        cumplen++;
                    } else {
                        noCumplen++;
                    }
                    //Condición anidada
                    String observacion;
                    if (distancia >= 200) {
                        if (distancia == 500) {
                            observacion = "Recorrido máximo permitido";
                        } else if (distancia >= 375) {
                            observacion = "Ruta de larga distancia";
                        } else {
                            observacion = "Cumple la meta";
                        }
                    } else {
                        if (distancia < 25) {
                            observacion = "Recorrido muy corto";
                        } else {
                            observacion = "Por debajo de la meta";
                        }
                    }
                    System.out.println(distancia + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Conductor " + p + ": suma = " + sumaGrupo
                        + ", promedio = " + promedioGrupo
                        + ", mayor = " + mayorGrupo
                        + ", menor = " + menorGrupo);
                //Acumulación general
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
            if (promedio >= 375) {
                clasificacionFinal = "Muy larga";
            } else if (promedio >= 250) {
                clasificacionFinal = "Larga";
            } else if (promedio >= 125) {
                clasificacionFinal = "Media";
            } else {
                clasificacionFinal = "Corta";
            }
            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);
            System.out.println("Corta: " + contCorta);
            System.out.println("Media: " + contMedia);
            System.out.println("Larga: " + contLarga);
            System.out.println("Muy larga: " + contMuyLarga);
            System.out.println("Cumplen la meta: " + cumplen);
            System.out.println("No cumplen la meta: " + noCumplen);
            System.out.println("Clasificación final: " + clasificacionFinal);
            System.out.print("\n¿Desea repetir la operación? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}