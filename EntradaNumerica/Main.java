package EntradaNumerica;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print("Ingrese un número: ");
                int numero = sc.nextInt();
                System.out.println("Número ingresado correctamente: " + numero);
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Error: eso no es un número. Intente de nuevo.");
                sc.next(); // limpia el dato inválido
            }
        }

        sc.close();
    }
}
