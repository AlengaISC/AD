import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class ClasificaDirectorio {

    public static void segunExtension(String path) throws Exception {
        File dir = new File(path);
        if (!dir.isDirectory()) {
            throw new Exception("The path isn't a directory");
        } else {
            List<File> directories = new ArrayList<>();
            Map<String, List<File>> fileTypes = new HashMap<>();

            for (File file : dir.listFiles()) {
                if (file.isDirectory()) {
                    directories.add(file);
                } else {
                    String fileName = file.getName();
                    String fileExt = "";
                    int dotIndex = fileName.lastIndexOf('.');
                    if (dotIndex != -1) {
                        fileExt = fileName.substring(dotIndex + 1);
                    }

                    if (fileExt == "") {
                        fileExt = "NO EXTENSION";
                    }
                    fileTypes.computeIfAbsent(fileExt, k -> new ArrayList<>()).add(new File(fileName));
                }

            }

            if (!directories.isEmpty()) {
                System.out.println("DIRECTORIES: ");
                for (File directory : directories) {
                    System.out.println(" └── " + directory + "/");
                }
            }

            boolean didSomethingHappen = false;
            if (!fileTypes.keySet().isEmpty()) {
                System.out.println("\n\n[MOVING FILES ZONE]");

                for (String extension : fileTypes.keySet()) {
                    if (!fileTypes.get(extension).isEmpty()) {
                        File ext = new File(path + "/" + extension.toUpperCase());
                        System.out.println("\n" + extension.toUpperCase() + ": ");
                        // System.out.println("Size: " + fileTypes.get(extension).size());
                        if (!ext.exists() && ext.mkdir()) {
                            // DIRECTORY CREATED SUCCESSFULLY
                            for (File file : fileTypes.get(extension)) {
                                // Quick fix bc the file had the wrong path somehow
                                File newFile = new File(ext.getAbsolutePath() + "/" + file.getName());
                                if (newFile.createNewFile()) {
                                    // FILE CREATED SUCCESSFULLY
                                    System.out.println(" └── " + file.getName());

                                    // DELETED THE OLD FILE
                                    new File(path + "/" + file.getName()).delete();
                                    didSomethingHappen = true;
                                }
                            }
                        } else if (!fileTypes.get(extension).isEmpty()) {
                            for (File file : fileTypes.get(extension)) {
                                File newFile = new File(ext.getAbsolutePath() + "/" + file.getName());
                                if (newFile.createNewFile()) {
                                    // FILE CREATED SUCCESSFULLY
                                    System.out.println(" └── " + file.getName());

                                    // DELETED THE OLD FILE
                                    new File(path + "/" + file.getName()).delete();
                                    didSomethingHappen = true;
                                } else {
                                    throw new Exception(
                                            "A file you're trying to move already exists inside the sorted directories");
                                }
                            }
                        } else {
                            throw new Exception("Couldn't move files");
                        }
                    }
                }
            }

            // if (didSomethingHappen)
            // System.out.println("Something happened");
            // else
            // System.out.println("Nothing happened");

        }
    }

}
