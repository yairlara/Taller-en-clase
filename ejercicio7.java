import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args){

        System.out.println("Bienvenido");

        Scanner scanner = new Scanner(System.in);
        int numero = 0;
        int mayor=0;
        int menor=3;

        for(int i = 1;i<=10;i++){

            System.out.println("ingrese un numero");
            numero = scanner.nextInt();

            if(numero> mayor){
                mayor = numero;
            }

            if(numero < menor){
                menor = numero;
            }
        }
        System.out.println("Mayor: "+mayor);
        System.out.println("Menor: "+menor);

    }
}
