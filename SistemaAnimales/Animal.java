public abstract class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto: cada hija DEBE decir cómo hace su propio sonido
    public abstract void hacerSonido();

    public String getNombre() {
        return nombre;
    }
}