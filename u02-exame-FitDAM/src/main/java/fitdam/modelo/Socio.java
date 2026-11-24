package fitdam.modelo;

/**
 * Socio del gimnasio FitDAM (una fila de la tabla socios).
 *
 * @author Alén Coira Figueira
 */
public class Socio {
    private int id;
    private String dni;
    private String nombre;
    private int anioNacimiento;
    private double cuotaMensual;

    /**
     * Constructor de un objeto Socio.
     * 
     * @param id
     *                           ID del Socio
     * @param dni
     *                           DNI del Socio
     * @param nombre
     *                           Nombre del Socio
     * @param anioNacimiento
     *                           Año de nacimiento del Socio
     * @param cuotaMensual
     *                           Cuota mensual del Socio (en €)
     */
    public Socio(int id, String dni, String nombre, int anioNacimiento, double cuotaMensual) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.anioNacimiento = anioNacimiento;
        this.cuotaMensual = cuotaMensual;
    }

    /**
     * Constructor de un objeto Socio con ID asignado automáticamente.
     * 
     * @param dni
     *                           DNI del Socio
     * @param nombre
     *                           Nombre del Socio
     * @param anioNacimiento
     *                           Año de nacimiento del Socio
     * @param cuotaMensuals
     *                           Cuota mensual del Socio (en €)
     */
    public Socio(String dni, String nombre, int anioNacimiento, double cuotaMensual) {
        this(0, dni, nombre, anioNacimiento, cuotaMensual);
    }

    @Override
    public String toString() {
        return String.format("%d | %s | %s | %d | " + this.cuotaMensual + " €", this.id, this.dni, this.nombre, this.anioNacimiento);
    }

    /**
     * @return ID del Socio
     */
    public int getId() {
        return id;
    }

    /**
     * @return DNI del Socio
     */
    public String getDni() {
        return dni;
    }

    /**
     * @return Nombre del Socio
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @return Año de nacimiento del Socio
     */
    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    /**
     * @return Cuota mensual del Socio (en €)
     */
    public double getCuotaMensual() {
        return cuotaMensual;
    }

}
