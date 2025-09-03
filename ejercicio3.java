import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("----- MENÚ DE CÁLCULO DE ÁREAS -----");
        System.out.println("1. Área de un Cuadrado");
        System.out.println("2. Área de un Rectángulo");
        System.out.println("3. Área de un Triángulo");
        System.out.println("4. Área de un Círculo");
        System.out.print("Elige una opción (1-4): ");
        int select=sc.nextInt();

        if (select >= 1 && select <= 4) {
            switch (select) {
                case 1: 
                    System.out.print("Ingresa el lado del cuadrado: ");
                    int lado = sc.nextInt();
                    int areaCuadrado = lado * lado;
                    System.out.println("Área del cuadrado: " + areaCuadrado);
                    break;
                case 2:
                    System.out.print("Ingresa la base del rectángulo: ");
                    int baseRect = sc.nextInt();
                    System.out.print("Ingresa la altura del rectángulo: ");
                    int alturaRect = sc.nextInt();
                    int areaRect = baseRect * alturaRect;
                    System.out.println("Área del rectángulo: " + areaRect);
                    break;
                case 3: 
                    System.out.print("Ingresa la base del triángulo: ");
                    int baseTri = sc.nextInt();
                    System.out.print("Ingresa la altura del triángulo: ");
                    int alturaTri = sc.nextInt();
                    int areaTri = (baseTri * alturaTri) / 2;
                    System.out.println("Área del triángulo: " + areaTri);
                    break;
                case 4: // Círculo
                    System.out.print("Ingresa el radio del círculo: ");
                    int radio = sc.nextInt();
                    double areaCirc = Math.PI * radio * radio;
                    System.out.println("Área del círculo: " + areaCirc);
                    break;
            }
        } else {
            System.out.println("Opción inválida. Debes elegir un número entre 1 y 4.");
        }

        sc.close();

    }
}
