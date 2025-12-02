package espe.poo.ejercicio.plataforma;

import espe.poo.ejercicio.contenido.ContenidoAudiovisual;

import java.util.ArrayList;

/**
 * Representa a un usuario de la plataforma.
 * Esta clase demuestra la relación de Agregación (un Usuario TIENE una lista de favoritos).
 * Contiene errores relacionados con el manejo de arrays que los estudiantes deben corregir.
 */
public class Usuario {
    private String username;
    private String password;

    private ArrayList<ContenidoAudiovisual> favoritos;
    private int contadorFavoritos = 0;

    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
        this.favoritos= new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getContadorFavoritos() {
        return contadorFavoritos;
    }

    public void setContadorFavoritos(int contadorFavoritos) {
        this.contadorFavoritos = contadorFavoritos;
    }

    public ArrayList<ContenidoAudiovisual> getFavoritos() {
        return favoritos;
    }

    public void setFavoritos(ArrayList<ContenidoAudiovisual> favoritos) {
        this.favoritos = favoritos;
    }

    /**
     * Agrega un contenido a la lista de favoritos del usuario.
     * --- ¡BUG! ---
     * 1. Este método no comprueba si el array 'favoritos' está lleno. Si se intenta agregar un 6to favorito,
     *    lanzará una excepción 'ArrayIndexOutOfBoundsException'.
     * 2. No comprueba si el contenido ya ha sido agregado previamente.
     */
    public void agregarFavorito(ContenidoAudiovisual contenido) {
        if (favoritos.contains(contenido)) {
            System.out.println(" Error: " + contenido.getTitulo() + "' ya está en tus favoritos.");
            return;
        }

        favoritos.add(contenido);
        contadorFavoritos++;
        System.out.println("Agregado: " + contenido.getTitulo() + "' a favoritos de " + this.username);
    }

    /**
     * Muestra los contenidos favoritos del usuario.
     */
    public void mostrarFavoritos() {
        System.out.println("---- Favoritos de " + this.username + " ----");

        if (favoritos.isEmpty()) {
            System.out.println("No tienes favoritos todavía.");
            return;
        }

        for (ContenidoAudiovisual contenido : favoritos) {
            // Determinar el tipo de contenido
            String tipo = "";
            if (contenido instanceof espe.poo.ejercicio.contenido.Pelicula) {
                tipo = "[Película]";
            } else if (contenido instanceof espe.poo.ejercicio.contenido.Serie) {
                tipo = "[Serie]";
            } else if (contenido instanceof espe.poo.ejercicio.contenido.Documental) {
                tipo = "[Documental]";
            }
            System.out.println("- " + tipo + " " + contenido.getTitulo() + " (" + contenido.getAnio() + ")");
        }
        System.out.println("------------------------------------");
    }
}
