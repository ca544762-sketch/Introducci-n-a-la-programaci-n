import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int precio = 0;
        int precioSnack = 25;
        int precioNombre = 30;

        System.out.println("¿De qué sabor quiere la tarta?");
        System.out.println("1. Manzana ($200)");
        System.out.println("2. Fresa ($250)");
        System.out.println("3. Chocolate");
        System.out.print("Seleccione opción (1-3): ");
        int opSabor = sc.nextInt();
        
            switch (opSabor) {
            case 1:
                precio = 200;
                break;
            case 2:
                precio = 250;
                break;
            case 3:
                System.out.println("¿Chocolate negro o blanco?");
                System.out.println("1. Negro ($280)");
                System.out.println("2. Blanco ($300)");
                System.out.print("Seleccione opción (1-2): ");
                int opChocolate = sc.nextInt();

                 if (opChocolate == 1) {
                    precio = 280;
                } else if (opChocolate == 2) {
                    precio = 300;
                } else {
                    System.out.println("Opción inválida. Se asigna chocolate negro por defecto.");
                    precio = 280;
                }
                break;
            default:
                System.out.println("Opción inválida.");
                return;
        }

        
       
        System.out.println("Seleccione un snack para la tarta ($25):");
        System.out.println("1. Fresa");
        System.out.println("2. Galleta");
        System.out.println("3. Durazno");
        System.out.println("4. Ninguno");

        System.out.print("Opción: ");
        int opcion = sc.nextInt();
       

        switch (opcion) {
            case 1: System.out.println("Fresa"); break;
            case 2: System.out.println("Galleta"); break;
            case 3: System.out.println("Durazno"); break;
            case 4: System.out.println("No se agregó snack.");
                precioSnack = 0;
             break;
            default:
                System.out.println("Opción inválida. No se agregó snack.");
                precioSnack = 0;
        }

        precio =precio+ precioSnack;

        System.out.println("¿Desea personalizar con nombre?");
        System.out.println("1. Si");
        System.out.println("2. No");
        System.out.print("Opción: ");
        int respuesta = sc.nextInt();
        if (respuesta==1) {
            precio=precio+ precioNombre;
        }

        System.out.println("Total a pagar: $" + precio);

        sc.close();
    }
}
