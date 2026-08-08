public class Main {
    public static void main(String[] args) {
        // Creamos objetos
        Perro miPerro = new Perro("Luna");
        Gato miGato = new Gato("Estrella");

        // Polimorfismo: un arreglo de tipo Animal (padre) guarda objetos de distinto tipo
        Animal[] animales = { miPerro, miGato };

        for (Animal a : animales) {
            a.hacerSonido(); // cada uno ejecuta SU PROPIA versión
        }
    }
}