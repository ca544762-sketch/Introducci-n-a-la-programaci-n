import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int preciobase = 50;
        int precioMie = 30;
        int precioPareja = 75;
        double Membresia = 0.10;

        System.out.println("=== CINE ===");
        System.out.print("Ingrese el número de personas: ");
            int entradas = sc.nextInt();

        System.out.println("Seleccione el día de la semana:");
        System.out.println("1. Lunes");
        System.out.println("2. Martes");
        System.out.println("3. Miércoles");
        System.out.println("4. Jueves");
        System.out.println("5. Viernes");
        System.out.println("6. Sábado");
        System.out.println("7. Domingo");
        System.out.print("Opción: ");
            int opDia = sc.nextInt();
        

        System.out.println("¿Tiene membresía?");
        System.out.println("1. Sí");
        System.out.println("2. No");
        System.out.print("Opción: ");
            int opMembresia = sc.nextInt();
        double total = 0;

         switch (opDia) {
            case 3: 
                total = entradas * precioMie;
                break;

            case 4: 
                int parejas = entradas / 2;
                int individuales = entradas % 2;
                total = (parejas * precioPareja) + (individuales * preciobase);
                break;

            default: 
                total = entradas * preciobase;
                break;
        }

        if (opMembresia == 1) {
            total = total - (total * Membresia);
        }

        System.out.println("Total a pagar: $" + total);

        sc.close();


    }
}
