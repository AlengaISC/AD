package fitdam.controlador;

import java.util.List;

import fitdam.conexion.ConexionBD;
import fitdam.vista.VistaConsola;
import fitdam.dao.InscripcionDAO;
import fitdam.dao.SocioDAO;
import fitdam.modelo.Inscripcion;
import fitdam.modelo.Socio;

/**
 * Controlador de FitDAM: repite el menú, pide los datos a la vista, llama a los DAO,
 * comprueba lo que devuelven y decide qué mensaje se muestra.
 *
 * @author Alén Coira Figueira
 */
public class ControladorFitDAM {

    /** Opción del menú que termina el programa. */
    private static final int OPCION_SALIR = 0;
    /** Última opción del menú. */
    private static final int OPCION_MAXIMA = 8;
    /** Año de nacimiento mínimo permitido (el máximo es el año actual: Year.now().getValue()). */
    private static final int ANIO_MINIMO = 1920;
    /** Valor máximo de la cuota mensual (columna cuota_mensual DECIMAL(6,2)). */
    private static final double CUOTA_MAXIMO = 999.99;
    /** Longitud máxima del nombre (columna nombre VARCHAR(100)). */
    private static final int LONGITUD_NOMBRE = 100;
    /** Longitud máxima de la actividad (columna actividad VARCHAR(50)). */
    private static final int LONGITUD_ACTIVIDAD = 50;

    /** Vista de consola: muestra el menú y los mensajes, y lee los datos del teclado. */
    private VistaConsola vista;
    /** Acceso a la tabla socios. */
    private SocioDAO socioDAO;
    /** Acceso a la tabla inscripciones. */
    private InscripcionDAO inscripcionDAO;

    /**
     * Crea el controlador con la vista y los DAO que usa.
     *
     * @param vista
     *                           vista de consola
     * @param socioDAO
     *                           acceso a la tabla socios
     * @param inscripcionDAO
     *                           acceso a la tabla inscripciones
     */
    public ControladorFitDAM(VistaConsola vista, SocioDAO socioDAO, InscripcionDAO inscripcionDAO) {
        this.vista = vista;
        this.socioDAO = socioDAO;
        this.inscripcionDAO = inscripcionDAO;
    }

    /**
     * Muestra el menú, pide la opción y la ejecuta. Se repite hasta que se elige la opción 0.
     * Con la opción 0 cierra la conexión con la base de datos y muestra un mensaje de despedida.
     */
    public void ejecutarMenu() {
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = vista.pedirEntero("Elige una opción: ", OPCION_SALIR, OPCION_MAXIMA);
            ejecutarOpcion(opcion);
        } while (opcion != OPCION_SALIR);
        ConexionBD.getInstancia().cerrarConexion();
        vista.mostrarMensaje("¡Hasta pronto!");
    }

    /**
     * Ejecuta la opción del menú elegida llamando al método que le corresponde.
     *
     * @param opcion
     *                   opción elegida (entre 1 y OPCION_MAXIMA)
     */
    private void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                crearTablas();
                break;
            case 2:
                cargarSociosDePrueba();
                break;
            case 3:
                darDeAltaSocio();
                break;
            case 4:
                modificarCuotaSocio();
                break;
            case 5:
                darDeBajaSocio();
                break;
            case 6:
                inscribirSocio();
                break;
            case 7:
                listarSocios();
                break;
            case 8:
                mostrarInscripcionesDeSocio();
                break;
            default:
                // Opción 0: el bucle de ejecutarMenu() termina
                break;
        }
    }

    /**
     * Opción 1 · Mantenimiento: crea las tablas socios e inscripciones si no existen
     * e informa al usuario del resultado de cada una.
     */
    private void crearTablas() {
        if (socioDAO.crearTablaSocios()) {
            vista.mostrarMensaje("Tabla socios creada correctamente");
        } else {
            vista.mostrarMensaje("Se ha producido un error al intentar crear la tabla socios");
        }

        if (inscripcionDAO.crearTablaInscripciones()) {
            vista.mostrarMensaje("Tabla inscripciones creada correctamente");
        } else {
            vista.mostrarMensaje("Se ha producido un error al intentar crear la tabla inscripciones");
        }
    }

    /**
     * Opción 2 · Cargar los socios de prueba: inserta los 6 socios del enunciado
     * y muestra cuántos se han insertado («Socios insertados: X de 6»).
     */
    private void cargarSociosDePrueba() {
        List<Socio> sociosPrueba = List.of(
                new Socio("12345678Z", "Ana López Varela", 1990, 39.90),
                new Socio("23456789X", "Brais Otero Pazos", 2001, 29.90),
                new Socio("34567890L", "Carmen Ríos Seoane", 1975, 45.00),
                new Socio("45678901D", "David Castro Lema", 1968, 45.00),
                new Socio("56789012B", "Elena Vidal Pena", 1999, 29.90),
                new Socio("67890123S", "Fernando Gil Souto", 1985, 39.90));
        int exito = 0;

        for (Socio socio : sociosPrueba) {
            int resultado = socioDAO.insertarSocio(socio);
            if (resultado == 1) {
                exito++;
            } else if (resultado == -2) {
                vista.mostrarMensaje("Ya existe un socio con el DNI " + socio.getDni() + ".");
            } else {
                vista.mostrarMensaje("Error al insertar el socio con el DNI " + socio.getDni());
            }
        }

        vista.mostrarMensaje("Socios insertados: " + exito + " de " + sociosPrueba.size());

    }

    /**
     * Opción 3 · Dar de alta un socio: pide el DNI, el nombre, el año de nacimiento y la cuota,
     * inserta el socio y muestra el mensaje según el resultado.
     */
    private void darDeAltaSocio() {
        String dni = vista.pedirDni("DNI: ");
        String nombre = vista.pedirTexto("Nombre: ", LONGITUD_NOMBRE);
        String anioNacimiento = vista.pedirFecha("Año de nacimiento: ");
        double cuotaMensual = vista.pedirDecimal("Cuota mensual (en €): ", CUOTA_MAXIMO);

        int respuesta = socioDAO.insertarSocio(new Socio(dni, nombre, Integer.parseInt(anioNacimiento.split("-")[0]), cuotaMensual));

        if (respuesta == 1) {
            vista.mostrarMensaje("Socio dado de alta correctamente.");
        } else if (respuesta == -2) {
            vista.mostrarMensaje("Ya existe un socio con ese DNI");
        } else {
            vista.mostrarMensaje("Ha ocurrido un error al intentar dar de alta el Socio");
        }
    }

    /**
     * Opción 4 · Modificar la cuota de un socio: pide el DNI y la nueva cuota,
     * modifica la cuota y muestra el mensaje según el resultado.
     */
    private void modificarCuotaSocio() {
        String dni = vista.pedirDni("DNI: ");
        double nuevaCuota = vista.pedirDecimal("Nueva cuota: ", CUOTA_MAXIMO);

        int resultado = socioDAO.modificarCuotaMensual(dni, nuevaCuota);
        if (resultado == 1) {
            vista.mostrarMensaje("Cuota modificada.");
        } else if (resultado == 0) {
            vista.mostrarMensaje("No existe ningún socio con el DNI " + dni + ".");
        } else {
            vista.mostrarMensaje("Error: no se ha podido modificar la cuota.");
        }
    }

    /**
     * Opción 5 · Dar de baja un socio: pide el DNI y confirmación (S/N);
     * si la respuesta es S, borra el socio y muestra el mensaje según el resultado.
     */
    private void darDeBajaSocio() {
        String dni = vista.pedirDni("DNI: ");
        int resultado = socioDAO.eliminarSocio(dni);

        if (resultado == 1) {
            vista.mostrarMensaje("Socio dado de baja.");
        } else if (resultado == 0) {
            vista.mostrarMensaje("No existe ningún socio con el DNI \"" + dni + "\"");
        } else if (resultado == -2) {
            vista.mostrarMensaje("No se puede dar de baja: el socio tiene inscripciones.");
        } else {
            vista.mostrarMensaje("Error: no se ha podido dar de baja el socio.");
        }
    }

    /**
     * Opción 6 · Inscribir a un socio en una actividad: pide el DNI, la actividad
     * y la fecha de inscripción (String aaaa-mm-dd), inserta la inscripción y muestra el mensaje
     * según el resultado.
     */
    private void inscribirSocio() {
        String dni = vista.pedirDni("DNI: ");
        String actividad = vista.pedirTexto("Actividad: ", LONGITUD_ACTIVIDAD);
        String fechaInscripcion = vista.pedirFecha("Fecha inscripción: ");

        int resultado = inscripcionDAO.insertarInscripcion(new Inscripcion(dni, actividad, fechaInscripcion));

        if (resultado == 1) {
            vista.mostrarMensaje("Inscripción registrada.");
        } else if (resultado == -2) {
            vista.mostrarMensaje("No existe ningún socio con el DNI " + dni + ": no se puede inscribir.");
        } else {
            vista.mostrarMensaje("Error: no se ha podido registrar la inscripción.");
        }
    }

    /**
     * Opción 7 · Listar los socios: muestra todos los socios ordenados por nombre,
     * uno por línea con el toString() de Socio.
     */
    private void listarSocios() {
        List<Socio> socios = socioDAO.obtenerSocios();

        if (socios.isEmpty()) {
            vista.mostrarMensaje("No hay socios.");
        } else {
            for (Socio socio : socios) {
                vista.mostrarMensaje(socio.toString());
            }
        }
    }

    /**
     * Opción 8 · Ver las inscripciones de un socio: pide el DNI, muestra el nombre del socio
     * y sus inscripciones (actividad y fecha aaaa-mm-dd) ordenadas por fecha.
     * Distingue si el socio no existe o si no tiene inscripciones.
     */
    private void mostrarInscripcionesDeSocio() {
        String dni = vista.pedirDni("DNI: ");

        List<Inscripcion> inscripciones = inscripcionDAO.obtenerInscripcionesDeSocio(dni);

        if (inscripciones == null) {
            vista.mostrarMensaje("No existe ningún socio con el DNI " + dni + ".");
        } else {
            Socio socio = socioDAO.buscarPorDni(dni);

            if (socio != null) {
                if (!inscripciones.isEmpty()) {
                    vista.mostrarMensaje("Inscripciones de " + socio.getNombre() + ": ");
                    for (Inscripcion inscripcion : inscripciones) {
                        vista.mostrarMensaje(inscripcion.toString());
                    }
                } else {
                    vista.mostrarMensaje(socio.getNombre() + " no tiene inscripciones.");
                }
            }
        }
    }

}
