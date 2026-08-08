package SistemaEmpleados;

public abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto: cada tipo de empleado calcula su pago distinto
    public abstract double calcularPago();

    public void mostrarPago() {
        System.out.println(nombre + " - Pago a recibir: $" + calcularPago());
    }
}