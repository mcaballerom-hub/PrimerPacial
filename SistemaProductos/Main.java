package SistemaProductos;

public class Main {
    public static void main(String[] args) {
        Producto p1 = new ProductoFisico("Audífonos", 45.00, 0.3);
        Producto p2 = new ProductoDigital("Ebook Java", 12.00, 5.5);

        Producto[] productos = { p1, p2 };

        for (Producto p : productos) {
            p.mostrarDetalles();
        }
    }
}