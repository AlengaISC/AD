package fitdam.modelo;

/**
 * Inscripción de un socio en una actividad (una fila de la tabla inscripciones).
 *
 * @author Alén Coira Figueira
 */
public class Inscripcion {
    private int id;
    private String dniSocio;
    private String actividad;
    private String fechaInscripcion;

    /**
     * Constructor de un objeto Inscripción.
     * 
     * @param id
     *                             ID de la Inscripción
     * @param dniSocio
     *                             DNI del Socio que realiza la Inscripción
     * @param actividad
     *                             Nombre de la actividad de la Inscripción
     * @param fechaInscripcion
     *                             Fecha en la que se ha realizado la Inscripción
     */
    public Inscripcion(int id, String dniSocio, String actividad, String fechaInscripcion) {
        this.id = id;
        this.dniSocio = dniSocio;
        this.actividad = actividad;
        this.fechaInscripcion = fechaInscripcion;
    }

    /**
     * Constructor de un objeto Inscripción con ID asignado automáticamente.
     * 
     * @param dniSocio
     *                             DNI del Socio que realiza la Inscripción
     * @param actividad
     *                             Nombre de la actividad de la Inscripción
     * @param fechaInscripcion
     *                             Fecha en la que se ha realizado la Inscripción
     */
    public Inscripcion(String dniSocio, String actividad, String fechaInscripcion) {
        this(-1, dniSocio, actividad, fechaInscripcion);
    }

    /**
     * @return ID de la Inscripción
     */
    public int getId() {
        return id;
    }

    /**
     * @return DNI del Socio que realiza la Inscripción
     */
    public String getDniSocio() {
        return dniSocio;
    }

    /**
     * @return Nombre de la actividad de la Inscripción
     */
    public String getActividad() {
        return actividad;
    }

    /**
     * @return Fecha en la que se ha realizado la Inscripción
     */
    public String getFechaInscripcion() {
        return fechaInscripcion;
    }

    @Override
    public String toString() {
        return String.format("%s | %s", this.fechaInscripcion, this.actividad);
    }

}
