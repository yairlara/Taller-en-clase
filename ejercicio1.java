import java.util.Scanner;

public class ejercicio1 {
    
    public static void main(String[] args){
        System.out.println("Bienvenido");

        Scanner scanner = new Scanner(System.in);

        double suma = 0;
        double nota = 0;
        
        for(int i=1;i<=5;i++){
            System.out.println("ingresa las notas:");
            nota = scanner.nextDouble();
            suma = suma + nota;
        }

        double promedio = suma / 5;

        System.out.println("Promedio");
        if(promedio<=5&&promedio>=4.5){
            System.out.println("Exelente");
        }else if(promedio<=4.4&&promedio>=4.0){
            System.out.println("Sobresaliente");
        }else if(promedio<=3.9&&promedio>=3.0){
            System.out.println("Aprovado");
        }
        else if(promedio<=2.9&&promedio>=0){
            System.out.println("Reprovado");
        }
        else{
            System.out.println("nota invalida");
        }
    
    }
}
