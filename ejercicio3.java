import java.util.Scanner;

public class ejercicio3 {

    public static void main(String[] args){

        System.out.println("Bienvenido");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un numero");
        int num = scanner.nextInt();

        for(int i = 1;i<=10;i++){
            System.out.println(num+"x"+i+"="+(num*i));
        }

    }      
    
}
