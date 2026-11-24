package fitdam.vista;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

/**
 * Vista de consola: muestra el menú y los mensajes, y lee y comprueba los datos del teclado.
 * Es la única clase que usa System.in.
 *
 * @author ProfesoradoDAM
 */
public class VistaConsola {

    /** Formato de fecha estricto: rechaza fechas imposibles como el 31/02. */
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    /** Único Scanner del programa. */
    private final Scanner teclado = new Scanner(System.in);

    /**
     * Muestra el menú principal.
     */
    public void mostrarMenu() {
        System.out.println();
        System.out.println("===== FitDAM =====");
        System.out.println("1. Mantenimiento");
        System.out.println("2. Cargar los socios de prueba");
        System.out.println("3. Dar de alta un socio");
        System.out.println("4. Modificar la cuota de un socio");
        System.out.println("5. Dar de baja un socio");
        System.out.println("6. Inscribir a un socio en una actividad");
        System.out.println("7. Listar los socios");
        System.out.println("8. Ver las inscripciones de un socio");
        System.out.println("0. Salir");
    }

    /**
     * Muestra un mensaje en una línea.
     *
     * @param mensaje texto que se muestra
     */
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    /**
     * Pide un número entero entre minimo y maximo, y lo repite hasta que es correcto.
     *
     * @param mensaje texto que se muestra antes de leer
     * @param minimo valor mínimo permitido
     * @param maximo valor máximo permitido
     * @return el número leído
     */
    public int pedirEntero(String mensaje, int minimo, int maximo) {
        int numero = 0;
        boolean datoCorrecto = false;
        while (!datoCorrecto) {
            String texto = leerLinea(mensaje);
            try {
                numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo) {
                    datoCorrecto = true;
                } else {
                    System.out.println("Tiene que estar entre " + minimo + " y " + maximo + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("«" + texto + "» no es un número entero.");
            }
        }
        return numero;
    }

    /**
     * Pide un número decimal mayor que 0 y como máximo maximo.
     *
     * @param mensaje texto que se muestra antes de leer
     * @param maximo valor máximo permitido
     * @return el número leído
     */
    public double pedirDecimal(String mensaje, double maximo) {
        double numero = 0;
        boolean datoCorrecto = false;
        while (!datoCorrecto) {
            String texto = leerLinea(mensaje);
            try {
                numero = Double.parseDouble(texto);
                // La comparación también descarta NaN e Infinity
                if (numero > 0 && numero <= maximo) {
                    datoCorrecto = true;
                } else {
                    System.out.println("Tiene que ser mayor que 0 y como máximo " + maximo + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("«" + texto + "» no es un número decimal válido. Usa el punto: 12.50");
            }
        }
        return numero;
    }

    /**
     * Pide un texto no vacío de como máximo longitudMaxima caracteres.
     *
     * @param mensaje texto que se muestra antes de leer
     * @param longitudMaxima número máximo de caracteres
     * @return el texto leído, sin espacios al principio ni al final
     */
    public String pedirTexto(String mensaje, int longitudMaxima) {
        String texto = "";
        boolean datoCorrecto = false;
        while (!datoCorrecto) {
            texto = leerLinea(mensaje);
            if (texto.isEmpty()) {
                System.out.println("No puede estar vacío.");
            } else if (texto.length() > longitudMaxima) {
                System.out.println("Como máximo " + longitudMaxima + " caracteres.");
            } else {
                datoCorrecto = true;
            }
        }
        return texto;
    }

    /**
     * Pide un DNI con el formato 8 dígitos y una letra mayúscula.
     * No comprueba si la letra es la correcta.
     *
     * @param mensaje texto que se muestra antes de leer
     * @return el DNI leído
     */
    public String pedirDni(String mensaje) {
        String dni = "";
        boolean datoCorrecto = false;
        while (!datoCorrecto) {
            dni = leerLinea(mensaje);
            if (dni.matches("[0-9]{8}[A-Z]")) {
                datoCorrecto = true;
            } else {
                System.out.println("«" + dni + "» no es un DNI válido (8 dígitos y una letra mayúscula).");
            }
        }
        return dni;
    }

    /**
     * Pide una fecha dd/mm/aaaa real y no posterior a hoy. Con Intro se usa la fecha de hoy.
     * Devuelve la fecha como texto con el formato de MySQL (aaaa-mm-dd), listo para
     * guardarlo en una columna DATE con setString.
     *
     * @param mensaje texto que se muestra antes de leer
     * @return la fecha leída en formato aaaa-mm-dd (por ejemplo, 2026-10-01)
     */
    public String pedirFecha(String mensaje) {
        LocalDate fecha = LocalDate.now();
        boolean datoCorrecto = false;
        while (!datoCorrecto) {
            String texto = leerLinea(mensaje);
            if (texto.isEmpty()) {
                fecha = LocalDate.now();
                datoCorrecto = true;
            } else {
                try {
                    fecha = LocalDate.parse(texto, FORMATO_FECHA);
                    if (fecha.isAfter(LocalDate.now())) {
                        System.out.println("La fecha no puede ser posterior a hoy.");
                    } else {
                        datoCorrecto = true;
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("«" + texto + "» no es una fecha válida (dd/mm/aaaa).");
                }
            }
        }
        // toString() de LocalDate devuelve siempre el formato ISO aaaa-mm-dd, el mismo que usa MySQL
        return fecha.toString();
    }

    /**
     * Pide una respuesta S o N (en mayúscula o minúscula).
     *
     * @param mensaje texto que se muestra antes de leer
     * @return true si la respuesta es S
     */
    public boolean pedirConfirmacion(String mensaje) {
        String respuesta = "";
        boolean datoCorrecto = false;
        while (!datoCorrecto) {
            respuesta = leerLinea(mensaje + " (S/N): ").toUpperCase();
            if (respuesta.equals("S") || respuesta.equals("N")) {
                datoCorrecto = true;
            } else {
                System.out.println("Responde S o N.");
            }
        }
        return respuesta.equals("S");
    }

    /**
     * Muestra el mensaje y lee una línea completa del teclado.
     *
     * @param mensaje texto que se muestra antes de leer
     * @return la línea leída, sin espacios al principio ni al final
     */
    private String leerLinea(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }
}
