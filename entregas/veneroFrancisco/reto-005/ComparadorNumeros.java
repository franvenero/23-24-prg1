import java.util.Scanner;

public class ComparadorNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer número: ");
        int primerOperando = scanner.nextInt();
        
        System.out.print("Ingresa el segundo número: ");
        int segundoOperando = scanner.nextInt();
        
        int valorMayor = primerOperando > segundoOperando ? primerOperando : segundoOperando;
        
        System.out.println("El número mayor es: " + valorMayor);
        
        scanner.close(); 
    }
}