package com.alenga.conexion;

/**
 * Datos de conexión con el servidor MySQL que se ejecuta en Docker.
 * Es la única clase en la que aparecen la URL, el usuario y la contraseña,
 * así que si algo cambia solo hay que tocarlo aquí.
 *
 * @author Alén Coira Figueira
 */
public final class ConfiguracionBD {

    public static final String DB_NAME = "biblioAlenCF";
    public static final String SERVER_URL = "jdbc:mysql://localhost:3306/";
    public static final String DB_URL = SERVER_URL + DB_NAME;
    public static final String USER = "dam";
    public static final String PASSWORD = "dam_2026";

    /**
     * Constructor privado: esta clase solo contiene constantes y no se instancia.
     */
    private ConfiguracionBD() {
    }
}
