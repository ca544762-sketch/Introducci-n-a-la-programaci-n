import java.util.Scanner;

public class edades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce tu edad:   ");
        int edad= sc.nextInt();

        if (edad<18) {
            System.out.println("Eres menor de edad");
        }else if(edad>=65){
            System.out.println("eres un adulto mayor");
        }else{
            System.out.println("eres un adulto");
        }
        sc.close();
    }
    
}
