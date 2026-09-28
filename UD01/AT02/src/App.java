import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // PRINT MENU LOOP
        int index = -1;
        do {
            clear();
            System.out.println("[--- AT02 FILTROS ---]\n");
            System.out.println("1) Filter java files on src/");
            System.out.println("2) Sort by extension");
            System.out.println("0) Exit");

            boolean valid = false;
            while (!valid) {
                System.out.print("\nSelect an option: ");
                if (sc.hasNextInt()) {
                    index = sc.nextInt();
                    sc.nextLine();
                    valid = true;
                } else {
                    System.out.println("Error. That was not a valid option");
                    sc.next();
                }
            }
            menuFunctions(index, sc);

        } while (index != 0);

        System.out.println("Goodbye!");

        sc.close();
    }

    public static void menuFunctions(int index, Scanner sc) {

        switch (index) {
            case 1:
                clear();
                String path1 = "/media/a24alencf/a24alencf_documentos/AD/UD01/AT02/src";
                // System.out.println("Files in " + path1 + "/ with the extension \"java\":\n");

                try {
                    Filtrar.filtrar(path1, "java");
                } catch (Exception e) {
                    System.out.println("ERROR. An exception has occurred: " + e.getMessage());
                }

                System.out.print("\nPress ENTER to continue...");
                sc.nextLine(); // Correctly waits for the ENTER key
                break;
            case 2:
                clear();
                String path2 = "testDir";
                System.out.println("Files inside " + path2 + "/ were sorted by extension:");

                try {
                    ClasificaDirectorio.segunExtension(path2);
                } catch (Exception e) {
                    System.out.println("ERROR. Here's what caused it: " + e.getMessage());
                }

                System.out.print("\nPress ENTER to continue...");
                sc.nextLine(); // Correctly waits for the ENTER key
                break;

            default:
                break;
        }
    }

    public static void clear() {
        // Clear console snippet
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
}
