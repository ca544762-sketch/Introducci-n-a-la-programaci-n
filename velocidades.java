
import java.util.Scanner;

public class velocidades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int multa;

        System.out.print("Ingrese la velocidad: ");
        int velocidad=sc.nextInt();
        System.out.print("¿Es tu cumpleaños: 1.Si 2.No  ");
        int cumple=sc.nextInt();


        if (cumple==1){
            System.out.println("No recibe multa");  
        }else{
            if (velocidad<=60){
                multa=0;
            }else if(velocidad<80){
                multa=1;
            }else{
                multa=2;
            }

            if (multa==0){
            System.out.println("No recibes multa");
            }else if (multa==1){
                System.out.println("recibe multa pequeña");
            }else{
                System.out.println("recibe multa grande");
            }

        }
    }   
    }

