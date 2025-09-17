package model;

import java.io.Serializable;

/**
 * The calss that represents a publication
 *
 * @author Adrián González Blanco
 *
 * @verison 1.0
 */
public class Publication implements Serializable {
    private String name;
    private String description;
    private int year;

    public Publication(String name, String description, int year) {
        setName(name);
        setDescription(description);
        setYear(year);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString(){
        return getName() + " - " + getYear() + " - " + getDescription();
    }
}
