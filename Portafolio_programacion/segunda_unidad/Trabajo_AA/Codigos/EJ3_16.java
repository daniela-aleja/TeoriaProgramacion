import java.util.Scanner;

public class EJ3_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 100;
            int contExcelente = 0, contBueno = 0, contRegular = 0, contInsuficiente = 0;
            int aprobados = 0, reprobados = 0;

            System.out.print("Cantidad de estudiantes a procesar: ");
            int numEstudiantes = sc.nextInt();
            while (numEstudiantes < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numEstudiantes = sc.nextInt();
            }
            for (int p = 1; p <= numEstudiantes; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 100;
                System.out.println("\nEstudiante " + p);

                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - promedio en puntos (0-100): ");
                    int calificacion = sc.nextInt();
                    while (calificacion < 0 || calificacion > 100) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 0 y 100. Ingrese nuevamente: ");
                        calificacion = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += calificacion;
                    //Condiciones simples
                    if (calificacion > mayorGrupo) {
                        mayorGrupo = calificacion;
                    }
                    if (calificacion < menorGrupo) {
                        menorGrupo = calificacion;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (calificacion / 10) {
                        case 10:
                        case 9:
                            clasificacion = "Excelente";
                            contExcelente++;
                            break;
                        case 8:
                            clasificacion = "Bueno";
                            contBueno++;
                            break;
                        case 7:
                            clasificacion = "Regular";
                            contRegular++;
                            break;
                        default:
                            clasificacion = "Insuficiente";
                            contInsuficiente++;
                            break;
                    }
                    //Condición doble
                    if (calificacion >= 70) {
                        aprobados++;
                    } else {
                        reprobados++;
                    }
                    //Condición anidada
                    String observacion;
                    if (calificacion >= 70) {
                        if (calificacion == 100) {
                            observacion = "Calificación perfecta";
                        } else if (calificacion >= 90) {
                            observacion = "Sobresaliente";
                        } else {
                            observacion = "Aprobado";
                        }
                    } else {
                        if (calificacion < 40) {
                            observacion = "Requiere refuerzo urgente";
                        } else {
                            observacion = "Cerca de aprobar";
                        }
                    }
                    System.out.println(calificacion + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Estudiante " + p + ": suma = " + sumaGrupo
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
            if (promedio >= 90) {
                clasificacionFinal = "Excelente";
            } else if (promedio >= 80) {
                clasificacionFinal = "Bueno";
            } else if (promedio >= 70) {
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