package SistemaProductos;

public class ProductoDigital extends Producto {
    private double tamañoMB;

    public ProductoDigital(String nombre, double precio, double tamañoMB) {
        super(nombre, precio);
        this.tamañoMB = tamañoMB;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Producto Digital: " + nombre + " | Precio: $" + precio 
            + " | Tamaño: " + tamañoMB + "MB | Descarga inmediata");
    }
}