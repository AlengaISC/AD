import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FicheroBinario {
    private File file;

    public FicheroBinario(String file) throws Exception {
        this.file = new File(file);

        if (!this.file.exists()) {
            try {
                if (this.file.createNewFile()) {
                    System.out.println("File created successfully");
                } else {
                    throw new Exception("The file couldn't be created");
                }

            } catch (IOException e) {
                System.out.println("I/O ERROR: " + e.getMessage());
            }
        } else {
            System.out.println("The file already exists");
        }
    }

    public File getFile() {
        return file;
    }

    public void escribir(String text) {
        try (FileOutputStream fos = new FileOutputStream(text)) {
            fos.write(text.getBytes());

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public void append(String text) {
        try (FileOutputStream fos = new FileOutputStream(text, true)) {
            fos.write(text.getBytes());
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public void leer() {
        try (FileInputStream fis = new FileInputStream(this.file)) {
            int b; // Reads a byte

            System.out.println("Content of " + this.file.getName() + ": ");

            while ((b = fis.read()) != -1) {
                System.out.print((char) b);
            }

            System.out.print("\n");

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public void copiar(FicheroBinario ficheroDestino) {
        try (FileInputStream fis = new FileInputStream(this.file)) {
            // FileOutputStream fos = new FileOutputStream();
            // TODO

        } catch (Exception e) {

        }
    }
}