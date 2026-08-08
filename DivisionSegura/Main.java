package DivisionSegura;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese el numerador: ");
            int numerador = sc.nextInt();

            System.out.print("Ingrese el denominador: ");
            int denominador = sc.nextInt();

            int resultado = numerador / denominador;
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero.");
        } catch (InputMismatchException e) {
            System.out.println("Error: debe ingresar números enteros.");
        } finally {
            System.out.println("Operación finalizada.");
            sc.close();
        }
    }
}