package com.biblioteca.infrastructure.adapter;

/**
 * Clase legacy que simula un sistema antiguo con métodos incompatibles
 */
public class LegacyLibro {
    private final String bookTitle;
    private final String bookAuthor;
    private final String bookType;
    private final boolean isAvailable;
    
    public LegacyLibro(String bookTitle, String bookAuthor, String bookType, boolean isAvailable) {
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookType = bookType;
        this.isAvailable = isAvailable;
    }
    
    // Métodos con nombres diferentes (legacy)
    public String getBookTitle() { return bookTitle; }
    public String getBookAuthor() { return bookAuthor; }
    public String getBookType() { return bookType; }
    public boolean isBookAvailable() { return isAvailable; }
}
