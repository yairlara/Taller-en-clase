import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args){

        System.out.println("Bienvenido");

        Scanner scanner = new Scanner(System.in);

        double saldo = 1000000;
        int opcion;
        

        do{
            System.out.println("Elige una opcion:");
            System.out.println("1. Consultar saldo.");
            System.out.println("2. Retirar dinero.");
            System.out.println("3. Depositar dinero.");
            System.out.println("4. Salir.");

            opcion = scanner.nextInt();

            switch(opcion){
                case 1:
                    System.out.println("Saldo"+saldo);
                    break;

                case 2:
                    System.out.println("Cantidad a retirar: ");
                    double retirar = scanner.nextDouble();

                    if(retirar<= saldo){
                        saldo = saldo - retirar;
                        System.out.println("Retiro exitoso.");
                    }
                    else{
                        System.out.println("Saldo insuficiente.");
                    }
                    break;

                case 3:
                    System.out.println("Cantidad a depositar:");
                    double depositar = scanner.nextDouble();
                    saldo = saldo + depositar;
                    System.out.println("Deposito exitoso");  
                    
                    break;
                case 4:
                    System.out.println("Adios"); 
                    
                    break;
                    
                default:
                    System.out.println("Opcion invalida");  
                    break;  
                    
            }
    
        }while(opcion!=4);

        
    }
}
