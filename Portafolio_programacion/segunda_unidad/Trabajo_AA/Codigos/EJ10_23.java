import java.util.Scanner;
public class EJ10_23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 1000;
            int contMuyAlto = 0, contAlto = 0, contMedio = 0, contBajo = 0;
            int normales = 0, excesivos = 0;
            System.out.print("Cantidad de medidores a procesar: ");
            int numMedidores = sc.nextInt();
            while (numMedidores < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numMedidores = sc.nextInt();
            }
            for (int p = 1; p <= numMedidores; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 1000;
                System.out.println("\nMedidor " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - consumo en kilovatios hora (1-1000): ");
                    int consumo = sc.nextInt();
                    while (consumo < 1 || consumo > 1000) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 1 y 1000. Ingrese nuevamente: ");
                        consumo = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += consumo;
                    //Condiciones simples
                    if (consumo > mayorGrupo) {
                        mayorGrupo = consumo;
                    }
                    if (consumo < menorGrupo) {
                        menorGrupo = consumo;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (consumo / 250) {
                        case 4:
                        case 3:
                            clasificacion = "Muy alto";
                            contMuyAlto++;
                            break;
                        case 2:
                            clasificacion = "Alto";
                            contAlto++;
                            break;
                        case 1:
                            clasificacion = "Medio";
                            contMedio++;
                            break;
                        default:
                            clasificacion = "Bajo";
                            contBajo++;
                            break;
                    }
                    //Condición doble
                    if (consumo <= 600) {
                        normales++;
                    } else {
                        excesivos++;
                    }
                    //Condición anidada
                    String observacion;
                    if (consumo <= 600) {
                        if (consumo < 50) {
                            observacion = "Consumo mínimo";
                        } else if (consumo <= 300) {
                            observacion = "Consumo eficiente";
                        } else {
                            observacion = "Consumo moderado";
                        }
                    } else {
                        if (consumo == 1000) {
                            observacion = "Consumo máximo registrado";
                        } else if (consumo >= 800) {
                            observacion = "Alerta de sobreconsumo";
                        } else {
                            observacion = "Consumo elevado";
                        }
                    }
                    System.out.println(consumo + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados 
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Medidor " + p + ": suma = " + sumaGrupo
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
            if (promedio >= 750) {
                clasificacionFinal = "Muy alto";
            } else if (promedio >= 500) {
                clasificacionFinal = "Alto";
            } else if (promedio >= 250) {
                clasificacionFinal = "Medio";
            } else {
                clasificacionFinal = "Bajo";
            }
            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);
            System.out.println("Muy alto: " + contMuyAlto);
            System.out.println("Alto: " + contAlto);
            System.out.println("Medio: " + contMedio);
            System.out.println("Bajo: " + contBajo);
            System.out.println("Consumo normal: " + normales);
            System.out.println("Consumo excesivo: " + excesivos);
            System.out.println("Clasificación final: " + clasificacionFinal);
            System.out.print("\n¿Desea repetir la operación? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}

