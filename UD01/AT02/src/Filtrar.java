import java.io.File;
// import java.util.HashSet;
// import java.util.Set;

/**
 *
 * Filtrar Filters a directory
 */
public class Filtrar {

    /**
     * Filters the files of a directory
     * 
     * @param ruta      Path to the directory
     * @param extension Extension to filter by
     * 
     * @throws Exception If the specified path points to a non directory
     */
    public static void filtrar(String ruta, String extension) throws Exception {
        File file = new File(ruta);
        String[] fileNames;

        if (file.isDirectory()) {
            FiltrarNombre filter = new FiltrarNombre(extension);
            fileNames = file.list(filter);

            for (String fileName : fileNames) {
                System.out.println(fileName);
            }

        } else {
            throw new Exception("The specified path doesn't point to an existin directory");
        }
    }

}
