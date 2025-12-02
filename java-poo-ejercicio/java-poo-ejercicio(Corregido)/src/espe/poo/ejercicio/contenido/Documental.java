package espe.poo.ejercicio.contenido;
/**
 * NUEVA CLASE: Representa un Documental.
 * Hereda de ContenidoAudiovisual y demuestra el uso de herencia y polimorfismo.
 */
public class Documental extends ContenidoAudiovisual {

    private String tema;

    public static final String TIPO_CONTENIDO = "Documental";

    public Documental(String titulo, String genero, int anio, String tema) {
        super(titulo, genero, anio);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- " + TIPO_CONTENIDO + ": " + getTitulo() + " ---");
        System.out.println("Año: " + getAnio());
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + tema);
        System.out.println("Tipo: Contenido educativo y de divulgación");
    }

    @Override
    public String toString() {
        return "Documental: " + getTitulo() + " [" + tema + "]";
    }
}