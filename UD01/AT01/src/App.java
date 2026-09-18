import java.io.IOException;

public class App {
    public static void main(String[] args) throws Exception {
        // Snippet to clear the console
        System.out.print("\033[H\033[2J");
        System.out.print("\n\n");
        System.out.flush();

        System.out.println("[--E01--]");
        InfoFichero i = new InfoFichero("/media/a24alencf/a24alencf_documentos/AD/UD01/AT01/README.md");
        i.mostrarInfo();

        System.out.println("\n\n[--E02--]"); // Testing out the methods from E02

        // Create file
        try {
            ManejoFicheros.crearFichero("test01.txt");
        } catch (IOException e) {
            System.out.println("An IO Exception occurred trying to create the file");
            System.out.println("Details: " + e.getMessage());
        }

        // Delete file
        ManejoFicheros.borrarFichero("test01.txt");

        // Create directory
        ManejoFicheros.crearDirectorio("dir01");

        // Delete directory
        ManejoFicheros.borrarDirectorio("/media/a24alencf/a24alencf_documentos/AD/UD01/AT01/test");

        // List contents of a directory
        ManejoFicheros.listarDirectorio("/media/a24alencf/a24alencf_documentos/AD/UD01/AT01/");
    }
}

// Debería separar o main en métodos según o exercicio