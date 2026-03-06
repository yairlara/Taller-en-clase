import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int num = sc.nextInt();

        int factorial = 1;

        for(int i = 1; i <= num; i++){
            factorial *= i;
        }

        System.out.println("Factorial = " + factorial);
    }
    
}
