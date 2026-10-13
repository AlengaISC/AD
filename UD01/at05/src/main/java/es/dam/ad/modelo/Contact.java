package es.dam.ad.modelo;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

/**
 * Contacto
 */
public class Contact {
    private String name;
    private int phoneNumber;
    private boolean isFavorite;
    private int id;

    private static int idCount = 0;

    public Contact(String name, int phoneNumber, boolean isFavorite) {
        setName(name);
        setPhoneNumber(phoneNumber);
        setFavorite(isFavorite);
        setId();
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name. The name must not be empty.");
        } else {
            this.name = name;
        }
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    private void setPhoneNumber(int phoneNumber) {
        if (String.valueOf(phoneNumber).length() != 9) {
            throw new IllegalArgumentException("Invalid phone number. The phone number must not be a 9 digit number.");
        } else {
            this.phoneNumber = phoneNumber;
        }
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    private void setFavorite(boolean isFavorite) {
        this.isFavorite = isFavorite;
    }

    public int getId() {
        return id;
    }

    /**
     * Automatically asigns a unique id
     */
    private void setId() {
        this.id = idCount + 1;
        idCount++;
    }
}
