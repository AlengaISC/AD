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
            System.out.println("Name: " + file.getName());
            System.out.println("Relative path: " + file.getPath());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("Reading perms: "
                    + (file.canRead() ? "Has reading perms" : "Does not have reading perms"));
            System.out.println("Write perms: "
                    + (file.canWrite() ? "Has write perms" : "Does not have write perms"));
            System.out.println("Size: " + file.length() + "B");
            System.out.println("Is it a file? " + (file.isFile() ? "Yes" : "No"));
            System.out.println("Is it a directory? " + (file.isDirectory() ? "Yes" : "No"));
        } else {
            System.out.println("The specified path doesn't exist");
        }

    }
}
