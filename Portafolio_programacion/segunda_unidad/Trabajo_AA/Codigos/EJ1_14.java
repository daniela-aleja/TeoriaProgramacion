import java.util.Scanner;

public class EJ1_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;

        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 100;
            int contExcelente = 0, contBueno = 0, contRegular = 0, contInsuficiente = 0;
            int aprobados = 0, reprobados = 0;

            System.out.print("Cantidad de participantes a procesar: ");
            int numParticipantes = sc.nextInt();
            while (numParticipantes < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numParticipantes = sc.nextInt();
            }

            for (int p = 1; p <= numParticipantes; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 100;
                System.out.println("\nParticipante " + p);

                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - nivel alcanzado (0-100): ");
                    int puntos = sc.nextInt();
                    while (puntos < 0 || puntos > 100) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 0 y 100. Ingrese nuevamente: ");
                        puntos = sc.nextInt();
                    }

                    validos++;
                    sumaGrupo += puntos;

                    // Condiciones simples
                    if (puntos > mayorGrupo) {
                        mayorGrupo = puntos;
                    }
                    if (puntos < menorGrupo) {
                        menorGrupo = puntos;
                    }

                    // Condición múltiple
                    String clasificacion;
                    if (puntos >= 90) {
                        clasificacion = "Excelente";
                        contExcelente++;
                    } else if (puntos >= 75) {
                        clasificacion = "Bueno";
                        contBueno++;
                    } else if (puntos >= 60) {
                        clasificacion = "Regular";
                        contRegular++;
                    } else {
                        clasificacion = "Insuficiente";
                        contInsuficiente++;
                    }

                    //Condición doble
                    if (puntos >= 60) {
                        aprobados++;
                    } else {
                        reprobados++;
                    }

                    //Condición anidada
                    String observacion;
                    if (puntos >= 60) {
                        if (puntos == 100) {
                            observacion = "Puntaje perfecto";
                        } else if (puntos >= 90) {
                            observacion = "Sobresaliente";
                        } else {
                            observacion = "Aprobado";
                        }
                    } else {
                        if (puntos < 40) {
                            observacion = "Requiere refuerzo urgente";
                        } else {
                            observacion = "Cerca de aprobar";
                        }
                    }

                    System.out.println(puntos + " = " + clasificacion + " (" + observacion + ")");
                }

                // Resultados parciales del grupo
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Participante " + p + ": suma = " + sumaGrupo
                        + ", promedio = " + promedioGrupo
                        + ", mayor = " + mayorGrupo
                        + ", menor = " + menorGrupo);

                // Acumulación general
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
            if (promedio >= 90) {
                clasificacionFinal = "Excelente";
            } else if (promedio >= 75) {
                clasificacionFinal = "Bueno";
            } else if (promedio >= 60) {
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
            System.out.println("Aprobados: " + aprobados);
            System.out.println("Reprobados: " + reprobados);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.print("\n¿Desea repetir la operación? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');

        sc.close();
    }
}