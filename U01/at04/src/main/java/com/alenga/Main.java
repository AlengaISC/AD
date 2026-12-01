package com.alenga;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int option = -1;
        boolean inputError = false;
        do {
            clear();
            printMenu();

            System.out.println("\n");
            if (inputError)
                System.out.println("Please enter a number");

            System.out.print("Select an option: ");
            if (sc.hasNextInt()) {
                option = sc.nextInt();
                sc.nextLine();
                inputError = false;
                menuOptions(option);

                System.out.println("Press ENTER to continue...");
                sc.nextLine();
            } else {
                inputError = true;
                sc.next();
            }
        } while (option != 0);
        System.out.println("Bye!");

        sc.close();
    }

    public static void printMenu() {
        System.out.println("**** GESTOR DE ARCHIVOS ****");
        System.out.println("1. Start reading");
        System.out.println("2. List files");
        System.out.println("3. Create backup");
        System.out.println("4. Process file");
        System.out.println("5. Rename file");
        System.out.println("6. Move to trash");
        System.out.println("7. Empty trash");
        System.out.println("0. Exit");
    }

    public static void menuOptions(int option) {
        Path data = Paths.get("data"); // Datos
        switch (option) {

            case 1: // Start reading
                clear();
                System.out.println("Start reading...");

                // [DATA DIRECTORY]
                if (!Files.isDirectory(data) && !Files.exists(data)) {
                    try {
                        Files.createDirectory(data); // Creating the directory data
                        System.out.println("Created directory " + data.toAbsolutePath());
                    } catch (Exception e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                    }

                    // [IN DIRECTORY]
                    Path in = Paths.get("data", "in"); // Entrada
                    try {
                        if (!Files.isDirectory(in) && !Files.exists(in)) {
                            Files.createDirectory(in); // Creating the directory it
                            System.out.println("Created directory " + in.toAbsolutePath());
                        } else if (!Files.isDirectory(in) && Files.exists(in)) {
                            throw new PathIsFileException();
                        }
                    } catch (PathIsFileException e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                        try {
                            Files.delete(in);
                            Files.createDirectory(in); // Creating the directory it
                            System.out.println("Created directory " + in.toAbsolutePath());
                        } catch (Exception e2) {
                            System.out.println("AN UNEXPECTED ERROR HAS OCCURRED: " + e2.getMessage());
                        }
                    } catch (IOException e) {
                        System.out.println("AN I/O EXCEPTION HAS OCCURRED: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                    }
                    createFiles(in);

                    // [PROCESSED DIRECTORY]
                    Path processed = Paths.get("data", "processed"); // Procesados
                    try {
                        if (!Files.isDirectory(processed) && !Files.exists(processed)) {
                            Files.createDirectory(processed); // Creating the directory processed
                            System.out.println("Created directory " + processed.toAbsolutePath());
                        } else if (!Files.isDirectory(processed) && Files.exists(processed)) {
                            throw new PathIsFileException();
                        }
                    } catch (PathIsFileException e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                        try {
                            Files.delete(processed);
                            Files.createDirectory(processed); // Creating the directory processed
                            System.out.println("Created directory " + processed.toAbsolutePath());
                        } catch (Exception e2) {
                            System.out.println("AN UNEXPECTED ERROR HAS OCCURRED: " + e2.getMessage());
                        }
                    } catch (IOException e) {
                        System.out.println("AN I/O EXCEPTION HAS OCCURRED: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                    }

                    // [BACKUP DIRECTORY]
                    Path backup = Paths.get("data", "backup"); // Backup
                    try {
                        if (!Files.isDirectory(backup) && !Files.exists(backup)) {
                            Files.createDirectory(backup); // Creating the directory backup
                            System.out.println("Created directory " + backup.toAbsolutePath());
                        } else if (!Files.isDirectory(backup) && Files.exists(backup)) {
                            throw new PathIsFileException();
                        }
                    } catch (PathIsFileException e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                        try {
                            Files.delete(backup);
                            Files.createDirectory(backup); // Creating the directory backup
                            System.out.println("Created directory " + backup.toAbsolutePath());
                        } catch (Exception e2) {
                            System.out.println("AN UNEXPECTED ERROR HAS OCCURRED: " + e2.getMessage());
                        }
                    } catch (IOException e) {
                        System.out.println("AN I/O EXCEPTION HAS OCCURRED: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                    }

                    // [TRASH DIRECTORY]
                    Path trash = Paths.get("data", "trash"); // Papelera
                    try {
                        if (!Files.isDirectory(trash) && !Files.exists(trash)) {
                            Files.createDirectory(trash); // Creating the directory trash
                            System.out.println("Created directory " + trash.toAbsolutePath());
                        } else if (!Files.isDirectory(trash) && Files.exists(trash)) {
                            throw new PathIsFileException();
                        }
                    } catch (PathIsFileException e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                        try {
                            Files.delete(trash);
                            Files.createDirectory(trash); // Creating the directory trash
                            System.out.println("Created directory " + trash.toAbsolutePath());
                        } catch (Exception e2) {
                            System.out.println("AN UNEXPECTED ERROR HAS OCCURRED: " + e2.getMessage());
                        }
                    } catch (IOException e) {
                        System.out.println("AN I/O EXCEPTION HAS OCCURRED: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("AN ERROR HAS OCCURRED: " + e.getMessage());
                    }
                } else {
                    System.out.println("The directory \"data\" already exists");
                }
                break;

            case 2:
                listFiles(data);

            default:
                break;
        }

    }

    /**
     * Prints in console all files found inside the data/ folder's names and size.
     * 
     * @param dir "data/" directory to be
     * @return A int[] with the number of files found and the size of the directory (in bytes)
     */
    private static int[] listFiles(Path dir) {
        int fileCount = 0;
        int dirSize = 0;

        for (Path path : dir) {
            if (Files.isDirectory(path)) {
                int[] result = listFiles(path);
                fileCount = fileCount + result[0];
                dirSize = dirSize + result[1];

            } else if (Files.isRegularFile(path)) {
                try {
                    System.out.print(path.getFileName() + " " + Files.size(path) + " bytes");
                    dirSize = Math.toIntExact(dirSize + Files.size(path));
                    fileCount++;
                } catch (IOException e) {
                    System.out.println("IOException: " + e.getMessage());
                }

            } else {
                System.out.println("A non-file / directory was found.");
            }
        }

        return new int[] { fileCount, dirSize };
    }

    public static void makeBackup(Path dir, String fileName) {
        Path file = Paths.get(dir.toAbsolutePath().toString(), "in", fileName);

        try {
            Files.copy(file, Paths.get(dir.toAbsolutePath().toString(), "backup", fileName + ".bak"));
            System.out.println("File backed up successfully");
        } catch (Exception e) {
            System.out.println("IOException: " + e.getMessage());
        }

    }

    /**
     * Creates the test files "clients.txt", "products.txt" and "orders.txt" inside the specified directory.
     * 
     * @param dir Directory where the files will be created.
     */
    private static void createFiles(Path dir) {
        Path clients = Paths.get(dir.toAbsolutePath().toString(), "clients.txt");
        Path products = Paths.get(dir.toAbsolutePath().toString(), "products.txt");
        Path orders = Paths.get(dir.toAbsolutePath().toString(), "orders.txt");

        createFile(clients); // Create the clients.txt file
        createFile(products); // Create the products.txt file
        createFile(orders); // Create the orders.txt file
    }

    /**
     * Creates the specified Path as a file if possible. Handling all possible errors.
     * 
     * @param file Path of the file to be created.
     */
    private static void createFile(Path file) {
        if (!Files.exists(file)) {
            try {
                Files.createFile(file);
            } catch (Exception e) {
                System.out.println("AN ERROR HAS OCCURRED WHILE CREATING THE FILE: " + e.getMessage());
            }
        } else {
            System.out.println("The file " + file.toAbsolutePath() + " already exists");
        }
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
