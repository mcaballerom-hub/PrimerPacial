package SistemaBiblioteca;

public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 471);
        Revista revista1 = new Revista("National Geographic", "NatGeo", 245);

        // Polimorfismo: arreglo de tipo Material con objetos distintos
        Material[] materiales = { libro1, revista1 };

        for (Material m : materiales) {
            m.mostrarInformacion(); // cada uno ejecuta su propia versión
            System.out.println("-------------------");
        }
    }
}