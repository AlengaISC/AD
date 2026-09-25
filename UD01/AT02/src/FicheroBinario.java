import java.io.File;

public class FicheroBinario {
    private File file;

    public FicheroBinario(String file) {
        this.file = new File(file);
    }

    public File getFile() {
        return file;
    }

    public void escribir(String text) {
        // TODO
    }

    public void leer() {
        // TODO
    }

    public void copiar(FicheroBinario ficheroDestino) {
        // TODO
    }
}