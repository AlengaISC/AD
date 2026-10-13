package es.dam.ad.modelo;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Propietario
 */
public class Owner implements Serializable {
    private String name;
    private String email;
    private LocalDate creationDate;
    private transient String pin;

    public Owner(String name, String email, String pin) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name. Name must not be empty.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email. The email must contain an \"@\".");
        }
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("Invalid pin. The pin must be 4 digits long.");
        }

        setName(name);
        setEmail(email);
        setCreationDate(LocalDate.now());
        setPin(pin);
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    private void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    private void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public String getPin() {
        return pin;
    }

    private void setPin(String pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return "Nombre: " + getName() + "\nEmail: " + getEmail() + "\nPIN: " + getPin() + " (el PIN no se guarda en el archivo) "
                + "\nFecha de creación: " + getCreationDate();
    }

}
