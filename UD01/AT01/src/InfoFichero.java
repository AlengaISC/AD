import java.io.File;

public class InfoFichero {
    private File file;

    /**
     * Constructor for InfoFichero class
     * 
     * @param path Path to the file or directory
     */
    public InfoFichero(String path) {
        this.file = new File(path);
    }

    /**
     * Shows information about the specified path
     */
    public void mostrarInfo() {
        if (this.file.exists()) {
            System.out.println("Nombre: " + file.getName());
            System.out.println("Ruta relativa: " + file.getPath());
            System.out.println("Ruta absoluta: " + file.getAbsolutePath());
            System.out.println("Permiso de lectura: "
                    + (file.canRead() ? "Tiene permiso de lectura" : "No tiene permiso de lectura"));
            System.out.println("Permiso de lectura: "
                    + (file.canWrite() ? "Tiene permiso de escritura" : "No tiene permiso de escritura"));
            System.out.println("Tamaño: " + file.length() + "B");
            System.out.println("¿Es file? " + (file.isFile() ? "Sí" : "No"));
            System.out.println("¿Es directorio? " + (file.isDirectory() ? "Sí" : "No"));
        } else {
            System.out.println("La ruta indicada no existe");
        }

    }
}
