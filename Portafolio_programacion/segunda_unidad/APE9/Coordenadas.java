import java.util.Scanner;

public class Coordenadas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese las coordenadas en formato (x;y) o escriba 'salir':");
        String cord = sc.nextLine();
        while (!cord.equalsIgnoreCase("salir")) {
            String x = "";
            String y = "";
            boolean despuesComa = false;

            for (int i = 0; i < cord.length(); i++) {
                char c = cord.charAt(i);
                if (c == '(' || c == ')' || c == ' ') {
                    // Ignorar paréntesis y espacios
                } else if (c == ';') {
                    despuesComa = true;
                } else {
                    if (!despuesComa) {
                        x += c;
                    } else {
                        y += c;
                    }
                }
            }

            double cordx = Double.parseDouble(x);
            double cordy = Double.parseDouble(y);
            
            double radio = Math.sqrt((cordx * cordx) + (cordy * cordy));
            double angulo = Math.toDegrees(Math.atan2(cordy, cordx));
            
            if (angulo < 0) {
                angulo += 360;
            }

            System.out.println("Coordenadas rectangulares: (" + cordx + "; " + cordy + ")");
            System.out.printf("Coordenadas polares: (%.2f; %.2f°)%n", radio, angulo);
            
            System.out.println("Ingrese las siguientes cordenadas");
            cord = sc.nextLine();
        } 

        sc.close();
        System.out.println("Programa finalizado.");
    }
}