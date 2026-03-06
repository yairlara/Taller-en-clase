import java.util.Scanner;

public class ejercico2 {
    
public static void main(String[] args) {

    Scanner teclado = new Scanner (System.in);
    int opcion;
    double numero1, numero2, resultado;


do{
    System.out.println("/n----Menu de Operaciones----");
    System.out.println("1. ----Sumar----");
    System.out.println("2. ----Restar----");
    System.out.println("3. ----Multiplicar----");
    System.out.println("4. ----Dividir----");
    System.out.println("5. ----Salir----");
    System.out.println("----seleccione la operacion----");

    opcion = teclado.nextInt();

    if(opcion >= 1 && opcion <= 4 ){
        System.out.println("ingrese el primer valor");
        numero1 = teclado.nextInt();

        System.out.println("ingrese el segundo valor");
        numero2 = teclado.nextInt();

        switch (opcion) {
            case 1:
                resultado = numero1 + numero2;
                System.out.println("el resultado de la summa es. " + resultado);
                break;

            case 2:
                resultado = numero1 - numero2;
                System.out.println("el resultado de la resta es: " + resultado);
                break;
            case 3:
                resultado = numero1 * numero2;
                System.out.println("el resultado de la multiplicacion es: " + resultado);
                break;
            case 4:
                if(numero2 != 0){
                resultado = numero1 / numero2;
                System.out.println("el resultado de la division es: " + resultado);
                }else{
                    System.out.println("No se puede dividir entre cero.");
                }
                break;
                
                case 5:
                if(opcion != 5){
                System.out.println("saliendo del programa...");
            }
            default:
            if(opcion >5 && opcion < 1){
                System.out.println("opcion invalida...");
            }
                break;
        }
    }
} while (opcion != 5);
    
}
}
