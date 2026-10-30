import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Map<Character, String> morseMap = new HashMap<>();
        morseMap = readMorse(new File("/media/a24alencf/a24alencf_documentos/AD/UD01/AT03/data/morse.txt"));
        Scanner sc = new Scanner(System.in);

        // PRINT MENU LOOP
        int index = -1;
        do {
            clear();
            System.out.println("[--- AT03 MORSE ---]\n");
            System.out.println("1) Print current morseMap ");
            System.out.println("2) Get morse value of a character");
            System.out.println("3) Get character of a single morse code character");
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
            menuFunctions(index, sc, morseMap);

        } while (index != 0);

        System.out.println("Goodbye!");

        sc.close();

        sc.close();
    }

    /**
     * Performs the actions based on the menu index inserted.
     * 
     * @param option   Index selected on the menu.
     * @param sc       Scanner object for inputs.
     * @param morseMap Map storing the morse equivalent of each character.
     */
    public static void menuFunctions(int option, Scanner sc, Map<Character, String> morseMap) {
        clear();
        String input = "";
        switch (option) {
            case 1:
                printMap(morseMap);
                break;
            case 2:
                System.out.print("Insert a character: ");
                input = sc.nextLine();
                while (input.length() != 1) {
                    System.out.print("Input must be a single character: ");
                    input = sc.nextLine();
                }

                System.out.println("Morse for " + input + ": " + valorMorse(input.charAt(0), morseMap));
                break;
            case 3:
                System.out.print("Insert a character in morse code: ");
                input = sc.nextLine();
                while (input.length() <= 0) {
                    System.out.print("Input must be a character in morse code: ");
                    input = sc.nextLine();
                }

                char result = valorTexto(input, morseMap);
                if (!(result == '?')) {
                    System.out.println("Character of the specified morse code: " + valorTexto(input, morseMap));
                } else {
                    System.out.println("The morse code doesn not point to any character in the database");
                }
                break;

            default:
                System.out.println("The selected option is out of bounds.");
                break;
        }
        System.out.print("\nPress ENTER to continue...");
        sc.nextLine();
    }

    /**
     * Prints a visual representation of the morse equivalents for each character
     * stored on the Map.
     * 
     * @param morseMap Map storing the morse equivalent of each character.
     */
    public static void printMap(Map<Character, String> morseMap) {
        for (char key : morseMap.keySet()) {
            System.out.println("Key: " + key + " \nValue: " + morseMap.get(key));
        }
    }

    /**
     * Reads the File provided with the morse equivalent for each character, with
     * format "char";"morse".
     * 
     * @param morseFile File containing the morse equivalent for each character.
     * 
     * @return Returns the Map<Character, String> with each character and its equivalent morse code.
     * 
     * @throws IOException If the FileReader can't read the file for whatever reason.
     */
    public static Map<Character, String> readMorse(File morseFile) throws IOException {
        Map<Character, String> morseMap = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader(morseFile));

        String line;
        while ((line = reader.readLine()) != null) {
            morseMap.put(line.split(";")[0].charAt(0), line.split(";")[1]);
        }

        reader.close();
        return morseMap;
    }

    /**
     * Obtain the morse equivalent for the specified character.
     * 
     * @param character Character to obtain its morse equivalent.
     * @param morse     Map storing the morse equivalent of each character.
     * 
     * @return String with the morse equivalent of the specified character.
     */
    public static String valorMorse(char character, Map<Character, String> morseMap) {
        for (char key : morseMap.keySet()) {
            if (character == key) {
                return morseMap.get(key);
            }
        }

        return "";
        // throw new Exception("The char introduced (\"" + c + "\") wasn't found in the database");
    }

    /**
     * Obtain the character equivalent to the specified morse. Must recieve a single character in morse code.
     * 
     * @param codigo   String containing the morse code for a character. Must be a single character in morse code.
     * @param morseMap Map storing the morse equivalent of each character.
     * 
     * @return Returns the character equivalent to the specified String. Returns '?' if the morse code doesn't have a
     *         character assigned in the Map.
     */
    public static char valorTexto(String codigo, Map<Character, String> morseMap) {
        for (char key : morseMap.keySet()) {
            if (morseMap.get(key).equals(codigo)) {
                return key;
            }
        }
        return '?';
    }

    /**
     * Encode a file's content to morse. The file must only contain characters from a-z and numbers from 0-9. No special
     * characters are allowed.
     * 
     * @param ruta     Path to the file to be encoded.
     * @param morseMap Map storing the morse equivalent of each character.
     * 
     * @throws IOException If the file specified in path does not exist, is a directory rather than a regular file, or for
     *                     some other reason cannot be opened for reading.
     */
    public static void codificar(String ruta, Map<Character, String> morseMap) throws IOException {
        File fileToRead = new File(ruta);
        BufferedReader reader = new BufferedReader(new FileReader(fileToRead));
        String encodedContent = "";

        String newFileName = fileToRead.getName().replaceFirst("(\\.[^.]+)?$", "_morse$1");
        File resultFile = new File("data/" + newFileName);

        String line;
        while ((line = reader.readLine()) != null) {
            for (char c : line.toCharArray()) {
                if (morseMap.containsKey(c)) {
                    encodedContent = encodedContent + " " + morseMap.get(c);
                } else {
                    encodedContent = encodedContent + " / ";
                }

            }
            encodedContent = encodedContent + "\n";
        }
        reader.close();

        if (resultFile.exists())
            resultFile.delete();

        BufferedWriter writer = new BufferedWriter(new FileWriter(resultFile));
        writer.write(encodedContent);
        writer.close();
        System.out.println("File encoded:\n\n" + encodedContent);

        resultFile.createNewFile();
    }

    public static void descodificar(String ruta, Map<Character, String> morseMap) {

    }

    /**
     * Clears the console (vscode)
     */
    public static void clear() {
        // [----CLEAR CONSOLE----]
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
        // [----CLEAR CONSOLE----]
    }

}
