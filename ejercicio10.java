import java.util.Scanner;

public class ejercicio10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int secreto = 25;
        int numero;
        int intentos = 0;

        do{
            System.out.print("Adivina el numero: ");
            numero = sc.nextInt();

            intentos++;

            if(numero > secreto){
                System.out.println("El numero es menor");
            }else if(numero < secreto){
                System.out.println("El numero es mayor");
            }

        }while(numero != secreto);

        System.out.println("Correcto!");
        System.out.println("Intentos: " + intentos);
    }
    
}
