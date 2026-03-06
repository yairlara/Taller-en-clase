import java.util.Scanner;

public class ejercicio9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int ninos=0, adolescentes=0, adultos=0, adultosMayores=0;

        for(int i=1; i<=8; i++){
            System.out.print("Ingrese edad: ");
            int edad = sc.nextInt();

            if(edad <= 12){
                ninos++;
            }else if(edad <= 17){
                adolescentes++;
            }else if(edad <= 59){
                adultos++;
            }else{
                adultosMayores++;
            }
        }

        System.out.println("Niños: " + ninos);
        System.out.println("Adolescentes: " + adolescentes);
        System.out.println("Adultos: " + adultos);
        System.out.println("Adultos mayores: " + adultosMayores);
    }
}

