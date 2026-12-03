import java.util.Scanner;
public class EJ9_22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 30;
            int contMuyAlto = 0, contAlto = 0, contModerado = 0, contBajo = 0;
            int dentroLimite = 0, excedenLimite = 0;
            System.out.print("Cantidad de lectores a procesar: ");
            int numLectores = sc.nextInt();
            while (numLectores < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numLectores = sc.nextInt();
            }
            for (int p = 1; p <= numLectores; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 30;
                System.out.println("\nLector " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - libros prestados (0-30): ");
                    int libros = sc.nextInt();
                    while (libros < 0 || libros > 30) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 0 y 30. Ingrese nuevamente: ");
                        libros = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += libros;
                    //Condiciones simples
                    if (libros > mayorGrupo) {
                        mayorGrupo = libros;
                    }
                    if (libros < menorGrupo) {
                        menorGrupo = libros;
                    }
                    // Condición múltiple
                    String clasificacion;
                    switch (libros / 8) {
                        case 3:
                            clasificacion = "Muy alto";
                            contMuyAlto++;
                            break;
                        case 2:
                            clasificacion = "Alto";
                            contAlto++;
                            break;
                        case 1:
                            clasificacion = "Moderado";
                            contModerado++;
                            break;
                        default:
                            clasificacion = "Bajo";
                            contBajo++;
                            break;
                    }
                    //Condición doble
                    if (libros <= 20) {
                        dentroLimite++;
                    } else {
                        excedenLimite++;
                    }
                    //Condición anidada
                    String observacion;
                    if (libros <= 20) {
                        if (libros == 0) {
                            observacion = "Sin préstamos";
                        } else if (libros <= 5) {
                            observacion = "Préstamo ocasional";
                        } else {
                            observacion = "Préstamo regular";
                        }
                    } else {
                        if (libros == 30) {
                            observacion = "Máximo de préstamos alcanzado";
                        } else {
                            observacion = "Excede el límite recomendado";
                        }
                    }
                    System.out.println(libros + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Lector " + p + ": suma = " + sumaGrupo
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
            if (promedio >= 24) {
                clasificacionFinal = "Muy alto";
            } else if (promedio >= 16) {
                clasificacionFinal = "Alto";
            } else if (promedio >= 8) {
                clasificacionFinal = "Moderado";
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
            System.out.println("Moderado: " + contModerado);
            System.out.println("Bajo: " + contBajo);
            System.out.println("Dentro del límite: " + dentroLimite);
            System.out.println("Exceden el límite: " + excedenLimite);
            System.out.println("Clasificación final: " + clasificacionFinal);
            System.out.print("\n¿Desea repetir la operación? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}