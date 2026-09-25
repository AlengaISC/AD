import java.io.File;
// import java.util.HashSet;
// import java.util.Set;

/**
 *
 * Filtrar Filters a directory
 */
public class Filtrar {

    public static void filtrar(String ruta, String extension) {
        File path = new File(ruta);
        // Set<String> files = new HashSet<>();

        FiltrarNombre filter = new FiltrarNombre(extension);
        String[] files = path.list(filter);

        // for (String file : new File(ruta).list()) {
        // if (file.endsWith("." + extension)) {
        // // files.add(file);
        // }
        // }

        for (String file : files) {
            System.out.println(file);
        }
    }

}
