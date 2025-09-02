import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.print("Ingresa el primer numero:  ");
        int num1= scan.nextInt();
        System.out.print("Ingresa el segundo numero:  ");
        int num2=scan.nextInt();
        System.out.print("Ingresa el operador numerico:  ");
        String op=scan.next();
        int resultado;
        switch (op) {
            case "+":
                resultado=num1+num2;
                break;
            case "-":
            resultado=num1-num2;
                break;
            case "*":
            resultado=num1*num2;
                break;
            case "/":
                if (num1==0 || num2==0 ){
                System.out.println("Valor invalido:división entre cero");
                return;
                }
            resultado=num1/num2;
                break;
            default:
            System.out.println("Valor invalido");
            return;    
        }
        System.out.println("El resultado es:  "+resultado);
    }
}
