package SistemaBiblioteca;

public abstract class Material {
    protected String titulo;
    protected String autor;

    public Material(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    // Método abstracto: cada tipo de material muestra su info distinto
    public abstract void mostrarInformacion();
}