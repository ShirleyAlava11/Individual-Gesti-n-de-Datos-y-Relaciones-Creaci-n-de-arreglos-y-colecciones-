package espe.poo.ejercicio.contenido;

/**
 * Representa una Película. Hereda de ContenidoAudiovisual.
 * Contiene un error de encapsulamiento que debe ser corregido.
 */
public class Pelicula extends ContenidoAudiovisual {

    private String director;
    private int duracionMinutos;

    // Constante para representar el tipo de contenido.
    public static final String TIPO_CONTENIDO = "Película";

    public Pelicula(String titulo, String genero, int anio, String director, int duracionMinutos) {
        super(titulo, genero, anio);
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    /**
     * Implementación del método abstracto de la clase padre.
     */
    @Override
    public void mostrarDetalles() {
        System.out.println("--- " + TIPO_CONTENIDO + ": " + getTitulo() + " ---");
        System.out.println("Año: " + getAnio());
        System.out.println("Director: " + director);
        System.out.println("Género: " + getGenero());
        System.out.println("Duración: " + duracionMinutos + " minutos");
    }

    /**
     * Los estudiantes deben sobrescribir este método para que muestre
     * información más útil del objeto.
     */
    @Override
    public String toString() {
        return "Pelicula: " + getTitulo()+ " ("+ getAnio() + ") - Dir: "+director;
    }
}
