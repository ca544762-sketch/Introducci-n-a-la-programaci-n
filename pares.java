import java.util.Scanner;

public class pares {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int resultado;
        int ab, bc, ac;

        System.out.print("Ingrese un número:  ");
        int num1=scanner.nextInt();
        System.out.print("Ingrese otro número ");
        int num2=scanner.nextInt();
        System.out.print("Ingrese un número más:  ");
        int num3=scanner.nextInt();

        ab=num1+num2;
        bc=num2+num3;
        ac=num1+num3;
    
        //primera condicion
        if( ab==10||bc==10||ac==10){
            resultado=10;
        }
        //segunda condicion
            else if (ab==bc+10||ab==ac+10){
            resultado=5;
        }
                else{
                resultado=0;
        }
        System.out.println("El resultado es:"+resultado);
        scanner.close();

    }
}
