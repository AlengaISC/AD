package fitdam.conexion;

/**
 * Datos de conexión con el servidor MySQL que se ejecuta en Docker.
 * Es la única clase en la que aparecen la URL, el usuario y la contraseña,
 * así que si algo cambia solo hay que tocarlo aquí.
 *
 * La base de datos fitdam ya está creada: la crea Docker al arrancar el contenedor.
 *
 * @author ProfesoradoDAM
 */
public final class ConfiguracionBD {

    /** Nombre de la base de datos del examen (creada por Docker). No lo cambies. */
    public static final String NOMBRE_BD = "fitdam";

    /** URL de la base de datos: se usa para trabajar con las tablas socios e inscripciones. */
    public static final String URL_BD = "jdbc:mysql://localhost:3306/" + NOMBRE_BD;

    /** Usuario de MySQL definido en el fichero .env del entorno Docker. */
    public static final String USUARIO = "dam";

    /** Contraseña del usuario de MySQL definida en el fichero .env del entorno Docker. */
    public static final String CONTRASENA = "dam_2026";

    /**
     * Constructor privado: esta clase solo contiene constantes y no se instancia.
     */
    private ConfiguracionBD() {
    }
}
