import java.util.Scanner;
public class EJ6_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 10000;
            int contPremium = 0, contAlto = 0, contMedio = 0, contBajo = 0;
            int conMinimo = 0, sinMinimo = 0;
            System.out.print("Cantidad de clientes a procesar: ");
            int numClientes = sc.nextInt();
            while (numClientes < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numClientes = sc.nextInt();
            }
            for (int p = 1; p <= numClientes; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 10000;
                System.out.println("\nCliente " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - saldo en dólares (0-10000): ");
                    int saldo = sc.nextInt();
                    while (saldo < 0 || saldo > 10000) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 0 y 10000. Ingrese nuevamente: ");
                        saldo = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += saldo;
                    //Condiciones simples
                    if (saldo > mayorGrupo) {
                        mayorGrupo = saldo;
                    }
                    if (saldo < menorGrupo) {
                        menorGrupo = saldo;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (saldo / 2500) {
                        case 4:
                        case 3:
                            clasificacion = "Premium";
                            contPremium++;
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
                    if (saldo >= 1000) {
                        conMinimo++;
                    } else {
                        sinMinimo++;
                    }
                    //Condición anidada
                    String observacion;
                    if (saldo >= 1000) {
                        if (saldo == 10000) {
                            observacion = "Saldo máximo permitido";
                        } else if (saldo >= 7500) {
                            observacion = "Cliente preferencial";
                        } else {
                            observacion = "Cuenta activa";
                        }
                    } else {
                        if (saldo == 0) {
                            observacion = "Cuenta sin fondos";
                        } else if (saldo < 500) {
                            observacion = "Alerta de saldo crítico";
                        } else {
                            observacion = "Cerca del mínimo";
                        }
                    }
                    System.out.println(saldo + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados 
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Cliente " + p + ": suma = " + sumaGrupo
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
            if (promedio >= 7500) {
                clasificacionFinal = "Premium";
            } else if (promedio >= 5000) {
                clasificacionFinal = "Alto";
            } else if (promedio >= 2500) {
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
            System.out.println("Premium: " + contPremium);
            System.out.println("Alto: " + contAlto);
            System.out.println("Medio: " + contMedio);
            System.out.println("Bajo: " + contBajo);
            System.out.println("Con saldo mínimo: " + conMinimo);
            System.out.println("Bajo el saldo mínimo: " + sinMinimo);
            System.out.println("Clasificación final: " + clasificacionFinal);
            System.out.print("\n¿Desea repetir la operación? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}