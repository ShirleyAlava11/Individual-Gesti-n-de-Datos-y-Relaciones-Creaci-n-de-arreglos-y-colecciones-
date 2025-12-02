package espe.poo.ejercicio.util;

import java.util.Scanner;

/**
 * Clase de utilidad para manejar la entrada de datos.
 * El uso de una única instancia de Scanner puede ayudar a prevenir
 * problemas comunes con el flujo de entrada.
 */
public class ScannerUtils {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Retorna la instancia única del Scanner.
     * @return la instancia de Scanner.
     */
    public static Scanner getScanner() {
        return scanner;
    }

    /**
     * Cierra el Scanner. Debe ser llamado al final del programa.
     */
    public static void cerrarScanner() {
        scanner.close();
    }
}
