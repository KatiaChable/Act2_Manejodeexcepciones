import java.util.Scanner;

public class Verificador {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Número: ");
        try {
            int numero = scanner.nextInt();
            validarNumPar(numero);
            System.out.println("El número " + numero + " es par");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
        scanner.close();
        System.out.println("Fin del programa...");
        }
    }

    public static void validarNumPar(int n){
        if (n % 2 != 0) {
            throw new IllegalArgumentException("El número " + n + " es impar");
        }
    }
}