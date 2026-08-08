package SistemaProductos;

public class ProductoFisico extends Producto {
    private double peso;

    public ProductoFisico(String nombre, double precio, double peso) {
        super(nombre, precio);
        this.peso = peso;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Producto Físico: " + nombre + " | Precio: $" + precio 
            + " | Peso: " + peso + "kg | Requiere envío");
    }
}