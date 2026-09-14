import java.io.File;
import java.io.IOException;

public class ManejoFicheros {

    /**
     * Creates the specified file
     * 
     * @param fileToCreate Path to file
     * @throws IOException
     */
    public static void crearFichero(String fileToCreate) throws IOException {
        File file = new File(fileToCreate);

        if (!file.exists() && !file.isDirectory()) {
            file.createNewFile();
            System.out.println("File created successfully");
        } else if (file.isDirectory()) {
            System.out.println("The path specified is a directory");
        } else {
            System.out.println("The file already exists");
        }
    }

    /**
     * Deletes the specified file
     * 
     * @param fileToDelete Path to file
     * @throws IOException
     */
    public static void borrarFichero(String fileToDelete) throws IOException {
        File file = new File(fileToDelete);

        if (file.exists() && file.isFile()) {
            file.delete();
            System.out.println("File deleted successfully");
        } else if (file.isDirectory()) {
            System.out.println("The path specified is a directory");
        } else {
            System.out.println("The specified file doesn't exist");
        }
    }

    /**
     * Creates the specified directory
     * 
     * @param dirToCreate Path to directory
     */
    public static void crearDirectorio(String dirToCreate) {
        File file = new File(dirToCreate);

        if (file.exists() && file.isDirectory()) {
            System.out.println("The directory already exists");
        } else {
            file.mkdir();
            System.out.println("The directory was successfully created");
        }
    }

    /**
     * Deñetes the specified directory
     * 
     * @param dirToCreate Path to directory
     */
    public static void borrarDirectorio(String dirToDelete) {
        File file = new File(dirToDelete);

        if (file.exists() && file.isDirectory()) {
            file.delete();
            System.out.println("The directory was successfully deleted");
        } else {
            System.out.println("The directory doesn't exist or isn't a directory");
        }
    }

    /**
     * Lists all files and directories inside the specified path
     * 
     * @param path Path to directory
     */
    public static void listarDirectorio(String path) {
        File file = new File(path);

        if (file.exists() && file.isDirectory()) {
            System.out.println("\nFiles and directories on specified path:");
            String[] items = file.list();
            for (String item : items) {
                System.out.println(item + (new File(item).isDirectory() ? "/" : ""));
            }
        } else {
            System.out.println("The route specified doesn't exist or isn't a directory");
        }
    }
}
