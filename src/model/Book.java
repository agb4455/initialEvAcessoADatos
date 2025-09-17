package model;

/**
 * The calss that represents a book
 *
 * @author Adrián González Blanco
 *
 * @verison 1.0
 */
public class Book extends Publication {
    public Book(String name, String description, int year) {
        super(name, description, year);
    }

    @Override
    public String toString(){
        return "book - " + super.toString();
    }
}
