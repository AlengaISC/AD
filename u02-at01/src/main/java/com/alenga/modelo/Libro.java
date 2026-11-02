package com.alenga.modelo;

/**
 * Libro | Modelo de un libro de la base de datos.
 * 
 * @author Alén Coira Figueira
 */
public class Libro {
    private int id;
    private String title;
    private String author;
    private int publicationYear;
    private String isbn;

    /**
     * Crear un objeto libro todavía no almacenado en la base de datos, asignando un id automáticamente.
     * 
     * @param title           Título del libro.
     * @param author          Autor del libro.
     * @param publicationYear Año de publicación del libro.
     * @param isbn            Código ISBN del libro
     */
    public Libro(String title, String author, int publicationYear, String isbn) {
        this(0, title, author, publicationYear, isbn);
    }

    /**
     * Crear un objeto libro ya almacenado en la base de datos.
     * 
     * @param title           Título del libro.
     * @param author          Autor del libro.
     * @param publicationYear Año de publicación del libro.
     * @param isbn            Código ISBN del libro
     */
    public Libro(int id, String title, String author, int publicationYear, String isbn) {
        this.setId(id);
        this.setTitle(title);
        this.setAuthor(author);
        this.setPublicationYear(publicationYear);
        this.setIsbn(isbn);
    }

    /**
     * Devuelve el ID del libro.
     * 
     * @return El ID del libro.
     */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    /**
     * Devuelve el título del libro.
     * 
     * @return El título del libro.
     */
    public String getTitle() {
        return title;
    }

    private void setTitle(String title) {
        this.title = title;
    }

    /**
     * Devuelve el autor del libro.
     * 
     * @return El autor del libro.
     */
    public String getAuthor() {
        return author;
    }

    private void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Devuelve el año de publicación del libro.
     * 
     * @return El año de publicación del libro.
     */
    public int getPublicationYear() {
        return publicationYear;
    }

    private void setPublicationYear(int publicationYear) {
        if (String.valueOf(publicationYear).length() != 4) {
            throw new IllegalArgumentException("El año debe ser un número de 4 dígitos.");
        }
        this.publicationYear = publicationYear;
    }

    /**
     * Devuelve el ISBN del libro.
     * 
     * @return El ISBN del libro.
     */
    public String getIsbn() {
        return isbn;
    }

    private void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return this.getId() + " | " + this.getTitle() + " | " + this.getAuthor() + " | " + this.getPublicationYear() + " | "
                + this.getIsbn();
    }
}