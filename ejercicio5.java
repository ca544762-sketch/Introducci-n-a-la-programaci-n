import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
         System.out.println("horoscopos");
         System.out.print("Ingrese su mes de nacimiento:  ");
         int mes=sc.nextInt();
         System.out.print("Ingrese su dia de nacimiento:  ");
         int dia=sc.nextInt();
         if (mes>=12){
            System.out.println("valor invalido");
        sc.close();
         }
         if (dia>=31){
            System.out.println("Valor invalido");
            sc.close();
         }

         switch (mes) {
            case 1:
            if (dia<=19){
                System.out.println("Capricornio");
            }else if(dia<=31){
                System.out.println("Acuario");

            }break;
            case 2:
            if (dia>=1 && dia<=18){
                System.out.println("Acuario");
            }else if(dia<=29){
                System.out.println("Piscis");
            }break;
            case 3:
            if (dia>=1 && dia<=20){
                System.out.println("Piscis");
            }else if(dia<=31){
                System.out.println("Aries");
            }break;
            case 4:
            if (dia>=1 && dia<=19){
                System.out.println("Aries");
            }else if(dia<=30){
                System.out.println("Tauro");
            }break;
             case 5:
            if (dia>=1 && dia<=20){
                System.out.println("Tauro");
            }else if(dia<=31){
                System.out.println("Geminis");
            }break;
             case 6:
            if (dia>=1 && dia<=20){
                System.out.println("Geminis");
            }else if(dia<=30){
                System.out.println("Cancer");
            }break;
            case 7:
            if (dia>=1 && dia<=22){
                System.out.println("Cancer");
            }else if(dia<=31){
                System.out.println("Leo");
            }break;
            case 8:
            if (dia>=1 && dia<=22){
                System.out.println("Leo");
            }else if(dia<=31){
                System.out.println("Virgo");
            }break;
            case 9:
            if (dia>=1 && dia<=22){
                System.out.println("Virgo");
            }else if(dia<=30){
                System.out.println("Libra");
            }break;
            case 10:
            if (dia>=1 && dia<=22){
                System.out.println("Libra");
            }else if(dia<=31){
                System.out.println("Escorpio");
            }break;
            case 11:
            if (dia>=1 && dia<=21){
                System.out.println("Escorpio");
            }else if(dia<=30){
                System.out.println("sagitario");
            }break;
            case 12:
            if (dia>=1 && dia<=21){
                System.out.println("Sagitario");
            }else if(dia<=30){
                System.out.println("Capricornio");
            }break;
            default:
            System.out.println("Valor invalido");
                break;
         }


    }
    
}
