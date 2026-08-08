package SistemaEmpleados;

public class Main {
    public static void main(String[] args) {
        Empleado emp1 = new EmpleadoTiempoCompleto("Ana Pérez", 3500.00);
        Empleado emp2 = new EmpleadoPorHoras("Carlos López", 80, 15.50);

        
        Empleado[] empleados = { emp1, emp2 };

        for (Empleado e : empleados) {
            e.mostrarPago(); 
        }

       
        try {
            Empleado empInvalido = new EmpleadoTiempoCompleto("Empleado Prueba", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear empleado: " + e.getMessage());
        }
    }
}