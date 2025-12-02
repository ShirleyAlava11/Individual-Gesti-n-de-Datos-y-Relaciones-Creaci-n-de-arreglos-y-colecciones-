package espe.poo.ejercicio;

import espe.poo.ejercicio.contenido.ContenidoAudiovisual;
import espe.poo.ejercicio.contenido.Pelicula;
import espe.poo.ejercicio.contenido.Serie;
import espe.poo.ejercicio.contenido.Documental;
import espe.poo.ejercicio.plataforma.PlataformaStreaming;
import espe.poo.ejercicio.plataforma.Usuario;
import espe.poo.ejercicio.util.ScannerUtils;

import java.util.Scanner;

public class Main {
    // Variable de instancia para la plataforma. Podría ser 'static' si solo hay una.
    private static PlataformaStreaming plataforma = new PlataformaStreaming("Gemini Pelis");

    public static void main(String[] args) {
        precargarDatos(); // Carga datos de ejemplo para que el programa sea usable.
        mostrarMenuPrincipal();
        ScannerUtils.cerrarScanner(); // Cierra el scanner al salir.
    }

    /**
     * Muestra el menú principal y gestiona la interacción con el usuario.
     */
    public static void mostrarMenuPrincipal() {
        Scanner scanner = ScannerUtils.getScanner();
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n<<<<< Bienvenido a " + plataforma.getNombre() + ">>>>>");
            System.out.println("1. Ver catálogo de contenidos");
            System.out.println("2. Buscar un contenido por título");
            System.out.println("3. Iniciar sesión");
            System.out.println("4. Mostrar total de contenidos creados");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    plataforma.mostrarCatalogo();
                    break;
                case 2:
                    // Tarea: implementar la búsqueda.
                    System.out.print("Ingrese el título a buscar: ");
                    String titulo = scanner.nextLine();
                    ContenidoAudiovisual encontrado = plataforma.buscarContenidoPorTitulo(titulo);
                    if (encontrado != null) {
                        encontrado.mostrarDetalles();
                    } else {
                        System.out.println("No se encontró ningún contenido con ese título.");
                    }
                    break;
                case 3:
                    iniciarSesion(scanner);
                    System.out.println("Funcionalidad de inicio de sesión no implementada.");
                    break;
                case 4:
                    // Demuestra el uso de un método estático.
                    System.out.println("Total de contenidos instanciados: " + ContenidoAudiovisual.getContadorContenido());
                    break;
                case 5:
                    System.out.println("¡Gracias por usar " + plataforma.getNombre() + "!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    /*
     Implementacion del inicio de sesion y menu de usuario
     */
    private static void iniciarSesion(Scanner scanner) {
        System.out.print("Ingrese su nombre de usuario: ");
        String username = scanner.nextLine();

        Usuario usuario = plataforma.buscarUsuarioPorUsername(username);

        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.print("Ingrese su contraseña: ");
        String password = scanner.nextLine();

        if (!usuario.getPassword().equals(password)) {
            System.out.println("Contraseña incorrecta.");
            return;
        }

        System.out.println("¡Bienvenido/a, " + username + "!");
        menuUsuario(scanner, usuario);
    }

    private static void menuUsuario(Scanner scanner, Usuario usuario) {
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n===== Menú de " + usuario.getUsername() + " =====");
            System.out.println("1. Ver mis favoritos");
            System.out.println("2. Añadir un favorito");
            System.out.println("3. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    usuario.mostrarFavoritos();
                    break;
                case 2:
                    System.out.print("Ingrese el titulo del contenido a añadir: ");
                    String titulo = scanner.nextLine();
                    ContenidoAudiovisual contenido = plataforma.buscarContenidoPorTitulo(titulo);

                    if (contenido != null) {
                        usuario.agregarFavorito(contenido);
                    } else {
                        System.out.println("No se encontro ningun contenido con ese titulo.");
                    }
                    break;
                case 3:
                    System.out.println("Cerrando sesion...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }

    /**
     * Crea objetos de ejemplo y los carga en la plataforma para tener
     * datos con los que probar el programa desde el inicio.
     */
    public static void precargarDatos() {
        System.out.println("Cargando datos iniciales en la memoria...");

        // Contenidos
        ContenidoAudiovisual p1 = new Pelicula("Inception", "Ciencia Ficción", 2010, "Christopher Nolan", 148);
        ContenidoAudiovisual p2 = new Pelicula("The Matrix", "Ciencia Ficción", 1999, "Hermanas Wachowski", 136);
        ContenidoAudiovisual p3 = new Pelicula("Parasite", "Thriller", 2019, "Bong Joon Ho", 132);
        ContenidoAudiovisual s1 = new Serie("Breaking Bad", "Drama", 2008, 5, 62);
        ContenidoAudiovisual s2 = new Serie("Game of Thrones", "Fantasía", 2011, 8, 73);

        ContenidoAudiovisual d1 = new Documental("Planet Earth", "Naturaleza", 2006, "Naturaleza");
        ContenidoAudiovisual d2 = new Documental("Cosmos", "Ciencia", 2014, "Astronomía");
        ContenidoAudiovisual d3 = new Documental("The Social Dilemma", "Tecnología", 2020, "Redes Sociales");

        plataforma.agregarContenido(p1);
        plataforma.agregarContenido(p2);
        plataforma.agregarContenido(p3);
        plataforma.agregarContenido(s1);
        plataforma.agregarContenido(s2);
        plataforma.agregarContenido(d1);
        plataforma.agregarContenido(d2);
        plataforma.agregarContenido(d3);

        // Usuarios
        Usuario user1 = new Usuario("estudiante", "1234");
        Usuario user2 = new Usuario("profe", "poo");
        plataforma.registrarUsuario(user1);
        plataforma.registrarUsuario(user2);

        // El usuario "profe" ya tiene un favorito para que se pueda probar la funcionalidad.
        // Se agrega directamente el objeto 'p1' que ya fue instanciado.
        user1.agregarFavorito(p1);
        user1.agregarFavorito(d1);
        user2.agregarFavorito(p2);
        user2.agregarFavorito(s1);
    }
}
