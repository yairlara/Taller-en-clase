import java.util.Scanner;

public class ejercicio4 {

    public static void main(String[] args){
        System.out.println("Bienvenido");

        Scanner scanner = new Scanner(System.in);

        int positivos = 0;
        int negativos = 0;
        int cero = 0;

        int i = 1;

        while(i<=10){
            
            System.out.println("Ingrese los numero");
            int num = scanner.nextInt();

            if(num>0){
                positivos++;
            }else if(num<0){
                negativos++;
            }else{
                cero++;
            }

            i++;
        }

        System.out.println("Positivos "+positivos);
        System.out.println("Negativos "+negativos);
        System.out.println("Ceros "+cero);
    }     
    
}
