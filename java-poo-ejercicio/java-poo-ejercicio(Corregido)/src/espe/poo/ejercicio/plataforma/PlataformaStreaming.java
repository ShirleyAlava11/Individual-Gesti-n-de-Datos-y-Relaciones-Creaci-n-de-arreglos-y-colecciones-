package espe.poo.ejercicio.plataforma;

import espe.poo.ejercicio.contenido.ContenidoAudiovisual;
import java.util.ArrayList;

/**
 * Clase principal que representa la plataforma de streaming.
 * Demuestra la relación de Composición (la plataforma ESTÁ COMPUESTA por un catálogo y usuarios).
 * Contiene métodos que los estudiantes deben implementar.
 */
public class PlataformaStreaming {
    private final String nombre;
    private ArrayList<ContenidoAudiovisual> catalogo;
    private ArrayList<Usuario> usuarios;

    // --- TAREA CON ARRAY MULTIDIMENSIONAL ---
    // Matriz para registrar qué contenido ha sido visto por qué usuario.
    // La idea es: vistas[id_usuario][id_contenido] = true si lo ha visto.
    // Esto es conceptualmente complejo y requeriría mapear objetos a índices (0, 1, 2...).
    // Una tarea avanzada sería implementar un método que use esta matriz.
    private boolean[][] historialDeVistas;

    public PlataformaStreaming(String nombre) {
        // La inmutabilidad se demuestra aquí: el nombre de la plataforma no puede cambiar.
        this.nombre = nombre;
        // La plataforma se "compone" de estas listas. Si la plataforma se elimina,
        // estas listas también.
        this.catalogo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarContenido(ContenidoAudiovisual contenido) {
        this.catalogo.add(contenido);
    }

    public void registrarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    public void mostrarCatalogo() {
        System.out.println("===== Catálogo de " + this.nombre + " =====");
        for (ContenidoAudiovisual c : catalogo) {
            // Usa polimorfismo. Llama a toString() de Pelicula o Serie.
            System.out.println("- " + c.toString());
        }
        System.out.println("=======================================");
    }

    /**
     * --- ¡TAREA DE IMPLEMENTACIÓN! ---
     * Los estudiantes deben implementar la lógica de este método.
     * Debe buscar en la lista 'catalogo' y devolver el primer ContenidoAudiovisual
     * cuyo título coincida (ignorando mayúsculas/minúsculas) con el buscado.
     * Si no se encuentra, debe devolver null.
     *
     * @param titulo El título a buscar.
     * @return El ContenidoAudiovisual encontrado o null.
     */
    public ContenidoAudiovisual buscarContenidoPorTitulo(String titulo) {
        System.out.println("Buscando '" + titulo + "'...");

        // TODO: Implementar la lógica de búsqueda aquí.
        // Pista: Recorrer el ArrayList 'catalogo' con un bucle y usar
        // el método equalsIgnoreCase() de la clase String para comparar los títulos.

        for (ContenidoAudiovisual contenido : catalogo) {
            if (contenido.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Contenido encontrado!");
                return contenido;
            }
        }

        return null; // Placeholder
    }

    /**
     * --- ¡TAREA DE IMPLEMENTACIÓN! ---
     * Los estudiantes deben implementar la lógica de este método.
     * Debe buscar en la lista 'usuarios' y devolver el Usuario cuyo 'username'
     * coincida con el proporcionado.
     * Si no se encuentra, debe devolver null.
     *
     * @param username El nombre de usuario a buscar.
     * @return El Usuario encontrado o null.
     */
    public Usuario buscarUsuarioPorUsername(String username) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equalsIgnoreCase(username)) {
                return usuario;
            }
        }
        return null;
    }
    /**
     * EXTRA: Método para marcar contenido como visto.
     * Usa la matriz historialDeVistas.
     */
    public void marcarVisto(Usuario usuario, ContenidoAudiovisual contenido) {
        int indexUsuario = usuarios.indexOf(usuario);
        int indexContenido = catalogo.indexOf(contenido);

        if (indexUsuario >= 0 && indexContenido >= 0) {
            // Inicializar matriz si es necesario
            if (historialDeVistas == null) {
                historialDeVistas = new boolean[usuarios.size()][catalogo.size()];
            }

            historialDeVistas[indexUsuario][indexContenido] = true;
            System.out.println("Marcado '" + contenido.getTitulo() + "' como visto.");
        }
    }

    /**
     * EXTRA: Verifica si un usuario ha visto un contenido.
     */
    public boolean haVisto(Usuario usuario, ContenidoAudiovisual contenido) {
        if (historialDeVistas == null) {
            return false;
        }

        int indexUsuario = usuarios.indexOf(usuario);
        int indexContenido = catalogo.indexOf(contenido);

        if (indexUsuario >= 0 && indexContenido >= 0) {
            return historialDeVistas[indexUsuario][indexContenido];
        }

        return false;
    }
}
