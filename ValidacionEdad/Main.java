package ValidacionEdad;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean edadValida = false;

        while (!edadValida) {
            try {
                System.out.print("Ingrese su edad: ");
                int edad = sc.nextInt();

                if (edad < 0) {
                    
                    throw new IllegalArgumentException("La edad no puede ser negativa.");
                }

                System.out.println("Edad válida: " + edad + " años.");
                edadValida = true;

            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un número entero.");
                sc.next(); 
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}