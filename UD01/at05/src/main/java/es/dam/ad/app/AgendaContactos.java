package es.dam.ad.app;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.StackWalker.Option;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import es.dam.ad.modelo.Contact;
import es.dam.ad.modelo.Owner;

public class AgendaContactos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int option = -1;
        boolean inputError = false;

        do {
            clear();
            printMenu();
            System.out.println("\n");

            if (inputError) {
                System.out.println("Por favor introduce un número");
            }

            System.out.print("Elige una opción: ");
            if (sc.hasNextInt()) {
                option = sc.nextInt();
                sc.nextLine();
                inputError = false;

                if (option != 0 && option < 10 && option > 0) {
                    menuFunctions(option, sc);
                    System.out.println("\nPulsa ENTER para continuar...");
                    sc.nextLine();

                } else {
                    inputError = true;
                }

            } else {
                inputError = true;
                sc.next();
            }

        } while (option != 0);

        clear();
        System.out.println("Hasta la próxima!");

        sc.close();
    }

    /**
     * Prints the menu
     */
    public static void printMenu() {
        System.out.println("""
                [--- AGENDA de CONTACTOS ---]
                1. Configurar propietario
                2. Ver propietario guardado
                3. Añadir contacto
                4. Listar contactos
                5. Eliminar contacto
                6. Guardar agenda
                7. Cargar agenda
                8. Exportar contacto
                9. Importar contacto
                0. Salir
                                """);
    }

    public static void menuFunctions(int option, Scanner sc) {
        Path ownerPath = Paths.get("data", "owner.dat");
        Path contactListPath = Paths.get("data", "contactList.dat");

        switch (option) {
            case 1:
                saveOwner(createOwner(sc), ownerPath);
                break;

            case 2:
                clear();
                System.out.println("[Ver propietario guardado]\n");
                Optional<Owner> optionalOwner = readOwner(ownerPath);
                optionalOwner.ifPresent(owner -> System.out.println(owner));
                break;

            case 3:
                createContact(sc, contactListPath);
                break;

            default:
                break;
        }
    }

    // [---------------OWNER---------------]

    /**
     * Prompts for the creation of a Owner object. Looping until the Owner is created successfully.
     * 
     * @param sc Scanner object already initialized.
     * 
     * @return The Owner object created.
     */
    public static Owner createOwner(Scanner sc) {
        Owner owner = null;
        do {
            clear();
            System.out.println("[Configurar propietario]\n");
            System.out.print("Nombre (no debe estar vacío): ");
            String name = sc.nextLine();
            System.out.print("Email (debe contener un \"@\"): ");
            String email = sc.nextLine();
            System.out.print("PIN (debe tener 4 dígitos): ");
            String pin = sc.nextLine();

            try {
                owner = new Owner(name, email, pin);
            } catch (Exception e) {
                System.out.println("\nERROR: Make sure all fields meet the requirements.\nError message: " + e.getMessage());
                System.out.println("Press ENTER to continue...");
                sc.nextLine();
            }
        } while (owner == null);

        return owner;
    }

    /**
     * Saves the owner on the specified file Path
     * 
     * @param owner Owner object to be saved
     * @param path  Path to the file where the owner will be saved
     */
    public static void saveOwner(Owner owner, Path path) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path.toString()))) {
            oos.writeObject(owner);
            System.out.print("\nPropietario guardado correctamente.");
        } catch (IOException e) {
            System.err.println("\nError al serializar: " + e.getMessage());
        }
    }

    /**
     * Reads the owner object from the specified file Path
     * 
     * @param path Path to the file where the owner is stored
     * 
     * @return Optional with either the obtained Owner from the file OR an empty Optional object.
     */
    public static Optional<Owner> readOwner(Path path) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path.toString()))) {
            return Optional.of((Owner) ois.readObject());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al deserializar: " + e.getMessage());
            return Optional.empty();
        }
    }

    // [---------------CONTACTS---------------]

    /**
     * Prompts for the creation of a Contact object. Looping until the Contact is created successfully.
     * 
     * @param sc Scanner object already initialized.
     * 
     * @return The Contact object created.
     */
    public static Contact createContact(Scanner sc, Path contactListPath) {
        Contact contact = null;
        do {

            clear();
            System.out.println("[Añadir contacto]\n");
            System.out.print("Nombre (no puede estar vacío): ");
            String name = sc.nextLine();
            System.out.print("Teléfono (debe ser un número de 9 dígitos y no pertenecer a otro contacto en la agenda): ");
            String phoneNumberString = sc.nextLine();
            System.out.print("Es favorito? (S/N): ");
            String favoriteString = sc.nextLine();

            try {
                int phoneNumber = Integer.parseInt(phoneNumberString);
                ArrayList<Contact> contacts;

                Optional<ArrayList<Contact>> optionalContactList = readContactList(contactListPath);
                if (!optionalContactList.isEmpty()) {
                    contacts = optionalContactList.get();
                } else {
                    throw new Exception("Error while obtaining the contact list. The Optional is empty.");
                }

                for (Contact listContact : contacts) {
                    if (listContact.getPhoneNumber() == phoneNumber) {
                        throw new Exception("Duplicated phone number. The phone number can't be duplicated on the contact list.");
                    }
                }

                boolean favorite;

                if (favoriteString.equals("S")) {
                    favorite = true;
                } else if (favoriteString.equals("N")) {
                    favorite = false;
                } else {
                    throw new Exception("Incorrect favorite value. Make sure the introduced value is exactly \"S\" or \"N\" (UPPER CASE)");
                }

                contact = new Contact(name, phoneNumber, favorite);
            } catch (Exception e) {
                System.out.println("\nERROR: Make sure all fields meet the requirements.\nError message: " + e.getMessage());
                System.out.println("Press ENTER to continue...");
                sc.nextLine();
            }
        } while (contact == null);

        System.out.println("Objeto contacto ha sido creado con éxito.");

        return contact;
    }

    public static void saveContact(Contact contact, Path path) {

    }

    public static void readContact(Path path) {

    }

    public static void saveContactList(ArrayList<Contact> contactList, Path path) {

    }

    /**
     * Reads the contact list object from the specified file Path.
     * 
     * @param path Path to the file where the contact list is stored.
     * 
     * @return Optional with either the obtained Owner from the file OR an empty Optional object.
     */
    public static Optional<ArrayList<Contact>> readContactList(Path path) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path.toString()))) {

            Object obj = ois.readObject();

            if (!(obj instanceof List<?>)) {
                // This should never happen
            } else {
                // TODO
            }

            // TODO: Acabar esta parte
            return Optional.of((ArrayList<Contact>) ois.readObject());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al deserializar: " + e.getMessage());
            return Optional.empty();
        }
    }

    // public static ArrayList<Contact> readContactList(Path path) {

    // }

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