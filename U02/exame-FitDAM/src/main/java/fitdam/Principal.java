package fitdam;

import fitdam.controlador.ControladorFitDAM;
import fitdam.dao.InscripcionDAO;
import fitdam.dao.SocioDAO;
import fitdam.modelo.Socio;
import fitdam.vista.VistaConsola;

/**
 * Punto de entrada de la aplicación FitDAM.
 * Crea la vista, los DAO y el controlador, y le pide al controlador que muestre el menú.
 *
 * @author Alén Coira Figueira
 */
public class Principal {

    /**
     * Método principal del programa.
     *
     * @param args
     *                 argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        // Crea aquí la vista, los DAO y el controlador, y llama al método del controlador que muestra el menú

        System.out.println(new Socio("DNIEJEMPLO", "Juan", 2002, 19));

        VistaConsola vistaConsola = new VistaConsola();
        SocioDAO socioDAO = new SocioDAO();
        InscripcionDAO inscripcionDAO = new InscripcionDAO();
        ControladorFitDAM controlador = new ControladorFitDAM(vistaConsola, socioDAO, inscripcionDAO);

        controlador.ejecutarMenu();
    }
}
