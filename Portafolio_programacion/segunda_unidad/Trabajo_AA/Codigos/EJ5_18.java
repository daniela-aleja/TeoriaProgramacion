import java.util.Scanner;

public class EJ5_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int validos = 0, rechazados = 0, suma = 0;
            int mayor = 0, menor = 1000;
            int contOptimo = 0, contAdecuado = 0, contBajo = 0, contCritico = 0;
            int suficientes = 0, porReponer = 0;

            System.out.print("Cantidad de productos a procesar: ");
            int numProductos = sc.nextInt();
            while (numProductos < 1) {
                System.out.print("Debe ser al menos 1. Ingrese nuevamente: ");
                numProductos = sc.nextInt();
            }
            for (int p = 1; p <= numProductos; p++) {
                int sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 1000;
                System.out.println("\nProducto " + p);
                for (int r = 1; r <= 5; r++) {
                    System.out.print("Registro " + r + " - stock en unidades (0-1000): ");
                    int stock = sc.nextInt();
                    while (stock < 0 || stock > 1000) {
                        rechazados++;
                        System.out.print("Dato inválido. Debe estar entre 0 y 1000. Ingrese nuevamente: ");
                        stock = sc.nextInt();
                    }
                    validos++;
                    sumaGrupo += stock;
                    //Condiciones simples
                    if (stock > mayorGrupo) {
                        mayorGrupo = stock;
                    }
                    if (stock < menorGrupo) {
                        menorGrupo = stock;
                    }
                    //Condición múltiple
                    String clasificacion;
                    switch (stock / 250) {
                        case 4:
                        case 3:
                            clasificacion = "Óptimo";
                            contOptimo++;
                            break;
                        case 2:
                            clasificacion = "Adecuado";
                            contAdecuado++;
                            break;
                        case 1:
                            clasificacion = "Bajo";
                            contBajo++;
                            break;
                        default:
                            clasificacion = "Crítico";
                            contCritico++;
                            break;
                    }
                    //Condición doble
                    if (stock >= 500) {
                        suficientes++;
                    } else {
                        porReponer++;
                    }
                    //Condición anidada
                    String observacion;
                    if (stock >= 500) {
                        if (stock == 1000) {
                            observacion = "Almacén al máximo";
                        } else if (stock >= 750) {
                            observacion = "Existencias óptimas";
                        } else {
                            observacion = "Stock adecuado";
                        }
                    } else {
                        if (stock == 0) {
                            observacion = "Producto agotado";
                        } else if (stock < 250) {
                            observacion = "Reposición urgente";
                        } else {
                            observacion = "Reposición programada";
                        }
                    }
                    System.out.println(stock + " = " + clasificacion + " (" + observacion + ")");
                }
                //Resultados parciales del grupo
                double promedioGrupo = sumaGrupo / 5.0;
                System.out.println("Producto " + p + ": suma = " + sumaGrupo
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
            if (promedio >= 750) {
                clasificacionFinal = "Óptimo";
            } else if (promedio >= 500) {
                clasificacionFinal = "Adecuado";
            } else if (promedio >= 250) {
                clasificacionFinal = "Bajo";
            } else {
                clasificacionFinal = "Crítico";
            }
            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);
            System.out.println("Óptimo: " + contOptimo);
            System.out.println("Adecuado: " + contAdecuado);
            System.out.println("Bajo: " + contBajo);
            System.out.println("Crítico: " + contCritico);
            System.out.println("Stock suficiente: " + suficientes);
            System.out.println("Por reponer: " + porReponer);
            System.out.println("Clasificación final: " + clasificacionFinal);
            System.out.print("\n¿Desea repetir la operación? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}