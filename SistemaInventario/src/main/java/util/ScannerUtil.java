package util;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Utilidad para lectura robusta de datos por consola.
 * <p>
 * Evita las excepciones tipicas de {@link Scanner} cuando el usuario
 * ingresa texto en lugar de numeros, y valida campos vacios.
 * </p>
 *
 * @author SistemaInventario
 * @version 1.0.0
 */
public class ScannerUtil {

    private final Scanner scanner;

    /**
     * Constructor que recibe el scanner compartido.
     *
     * @param scanner scanner de la aplicacion
     */
    public ScannerUtil(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Lee una linea de texto no vacia. Si el usuario presiona Enter sin
     * escribir nada, vuelve a pedir el dato.
     *
     * @param mensaje texto a mostrar al usuario
     * @return texto ingresado (no vacio)
     */
    public String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println(Menu.color("rojo", "[X] El texto no puede estar vacio. Intente de nuevo."));
        }
    }

    /**
     * Lee una linea de texto que puede ser vacia.
     *
     * @param mensaje texto a mostrar al usuario
     * @return texto ingresado (puede ser vacio)
     */
    public String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    /**
     * Lee un entero positivo (incluye el cero).
     *
     * @param mensaje texto a mostrar al usuario
     * @return entero leido
     */
    public int leerEnteroPositivo(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine().trim();
                int valor = Integer.parseInt(input);
                if (valor < 0) {
                    System.out.println(Menu.color("rojo", "[X] El numero no puede ser negativo."));
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(Menu.color("rojo", "[X] Ingrese un numero entero valido."));
            }
        }
    }

    /**
     * Lee un entero cualquiera (puede ser negativo). Usado para IDs.
     *
     * @param mensaje texto a mostrar al usuario
     * @return entero leido
     */
    public int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println(Menu.color("rojo", "[X] El ID no puede estar vacio."));
                    continue;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(Menu.color("rojo", "[X] Ingrese un numero entero valido."));
            }
        }
    }

    /**
     * Lee un BigDecimal no negativo.
     *
     * @param mensaje texto a mostrar al usuario
     * @return BigDecimal leido
     */
    public BigDecimal leerPrecio(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine().trim().replace(",", ".");
                if (input.isEmpty()) {
                    System.out.println(Menu.color("rojo", "[X] El precio no puede estar vacio."));
                    continue;
                }
                BigDecimal valor = new BigDecimal(input);
                if (valor.signum() < 0) {
                    System.out.println(Menu.color("rojo", "[X] El precio no puede ser negativo."));
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(Menu.color("rojo", "[X] Ingrese un numero decimal valido (ej. 199.99)."));
            }
        }
    }

    /**
     * Lee una confirmacion si/no.
     *
     * @param mensaje texto a mostrar al usuario
     * @return true si la respuesta es 's' o 'si'
     */
    public boolean leerConfirmacion(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("s") || input.equals("si") || input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println(Menu.color("rojo", "[X] Responda con S (si) o N (no)."));
        }
    }
}
