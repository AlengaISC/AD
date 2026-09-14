public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\n\n\n\n\n");
        System.out.println("[--E01--]");
        InfoFichero i = new InfoFichero("/media/a24alencf/a24alencf_documentos/AD/AT01/README.md");
        i.mostrarInfo();

        System.out.println("\n\n[--E02--]");
        ManejoFicheros.crearFichero("test01.txt");
        ManejoFicheros.borrarFichero("test01.txt");
        ManejoFicheros.crearDirectorio("dir01");
        ManejoFicheros.borrarDirectorio("dir01");
        ManejoFicheros.listarDirectorio("/media/a24alencf/a24alencf_documentos/AD/AT01/");
    }
}