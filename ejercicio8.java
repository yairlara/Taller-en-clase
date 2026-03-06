import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String password = "java123";
        String intento;
        int intentos = 0;

        while(intentos < 3){
            System.out.print("Ingrese contraseña: ");
            intento = sc.nextLine();

            if(intento.equals(password)){
                System.out.println("Acceso concedido");
                break;
            }else{
                intentos++;
                System.out.println("Contraseña incorrecta");
            }
        }

        if(intentos == 3){
            System.out.println("Cuenta bloqueada");
        }
    }
}
