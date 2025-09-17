package model;

/**
 * The calss that represents a magazine
 *
 * @author Adrián González Blanco
 *
 * @verison 1.0
 */
public class Magazine extends Publication{
    public Magazine(String name, String description, int year) {
        super(name, description, year);
    }

    @Override
    public String toString(){
        return "Magazine - " + super.toString();
    }
}
