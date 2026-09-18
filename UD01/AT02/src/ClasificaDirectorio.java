import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClasificaDirectorio {

    public static void segunExtension(String path) {
        File dir = new File(path);
        if (!dir.isDirectory()) {
            // EXCEPTION
        } else {
            Map<String, List<File>> fileTypes = new HashMap<>();

            for (File file : dir.listFiles()) {
                String fileName = file.getName();
                String fileExt;
                int dotIndex = file.getName().indexOf('.');

                if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
                    fileExt = fileName.substring(dotIndex + 1);

                    if (!fileTypes.containsKey(fileExt)) {
                        fileTypes.put(fileExt, );null
                    }
                }

            }

            System.out.println("The following extensions have been found: " + fileTypes);

        }
    }

}
