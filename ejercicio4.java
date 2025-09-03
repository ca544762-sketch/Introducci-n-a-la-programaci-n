import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la hora (0-23): ");
        int hora = sc.nextInt();

        if (hora >= 0 && hora <= 23) {
            switch (hora) {
                case 6, 7, 8, 9, 10, 11, 12:
                    System.out.println("Buenos días");
                    break;
                case 13, 14, 15, 16, 17, 18, 19, 20:
                    System.out.println("Buenas tardes");
                    break;
                default:
                    System.out.println("Buenas noches");
                    break;
            }
        } else {
            System.out.println("Hora inválida. Por favor introduce un número entre 0 y 23.");
        }

        sc.close();

        
    }
}
