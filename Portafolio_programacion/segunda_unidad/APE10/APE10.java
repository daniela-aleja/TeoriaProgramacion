import java.util.Scanner;
public class APE10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float precioCafe = 1.50f;
        final float precioSandwich = 2.50f;
        final float precioJugo = 2.00f;

        float total = 0.0f;
        int cantidadClientes;
        System.out.println("Ingrese la cantidad de clientes del dia");
        cantidadClientes = sc.nextInt();
        for (int i = 1; i <= cantidadClientes; i++){
            sc.nextLine();
            System.out.println("Cliente "+ i);
            System.out.println("Ingrese el nombre del cliente");
            String nombreCliente = sc.nextLine();
            int tipoProdu = 0;
            while (tipoProdu < 1 || tipoProdu > 3) {
                System.out.println("Seleccione el producto");
                System.out.println("1. Cafe ($1.50)");
                System.out.println("2. Sandwich ($2.50)");
                System.out.println("3. Jugo natural ($2.00)");
                tipoProdu = sc.nextInt();
                if (tipoProdu < 1 || tipoProdu > 3) {
                    System.out.println("Producto no valido, escoja nuevamente");

                }
            }
            int cantidadProduc = 0;
            while (cantidadProduc <= 0) {
                System.out.println("Ingrese la cantidad de productos a comprar");
                cantidadProduc = sc.nextInt();
                if (cantidadProduc <= 0) {
                    System.out.println("La cantidad debe ser mayor a 0");
                }
            }
            float precioUni = 0.0f;
            String nombreProduc = "";
            switch (tipoProdu) {
                case 1:
                    precioUni = precioCafe;
                    nombreProduc = "Cafe";
                    break;
                case 2:
                    precioUni = precioSandwich;
                    nombreProduc = "Sandwich";
                    break;
                case 3:
                    precioUni = precioJugo;
                    nombreProduc = "Jugo Natural";
                    break;
            }
            float valorPagar = precioUni * cantidadProduc;
            System.out.println("Valor a pagar de "+ nombreCliente+" es: "+valorPagar);
            total = total + valorPagar;
        }
        
        System.out.println("Total recaudado en el dia: "+total);
        
        sc.close();
    }
}
