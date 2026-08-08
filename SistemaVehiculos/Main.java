package SistemaVehiculos;

public class Main {
    public static void main(String[] args) {
        Carro miCarro = new Carro("Toyota", "Corolla", 2022, 4);
        Moto miMoto = new Moto("Honda", "CB190R", 2023, false);

        Vehiculo[] vehiculos = { miCarro, miMoto };

        for (Vehiculo v : vehiculos) {
            v.mostrarDatos();
            System.out.println("-------------------");
        }
    }
}