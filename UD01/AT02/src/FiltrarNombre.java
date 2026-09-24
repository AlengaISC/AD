import java.io.File;
import java.io.FilenameFilter;

/**
 * 
 * FiltrarNombre aka FiltroPorExtension
 */
public class FiltrarNombre implements FilenameFilter {
    private String extension;

    /**
     * Constructor
     * 
     * @param ext the extension of the filter
     */
    public FiltrarNombre(String extension) {
        this.extension = extension;
    }

    @Override
    public boolean accept(File dir, String name) {
        return name.endsWith(this.extension);
    }

}
