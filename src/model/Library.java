package model;

import utils.FileUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The calss that represents the library
 *
 * @author Adrián González Blanco
 *
 * @verison 1.0
 */
public class Library {
    private Publication [] publications;
    private int publicationCount;

    public Library(){
        publications = new Publication [100];
        publicationCount = 0;
    }

    /**
     * Method that add a book
     *
     * @param name the name of the book
     * @param description  the descripcion of the book
     * @param year the publish year of the book
     */
    public void addBook(String name, String description, int year){
        Book book = new Book(name,description,year);
        publications[publicationCount] = book;
        publicationCount++;
    }

    /**
     * Method that add a magazine
     *
     * @param name the name of the Magazine
     * @param description  the descripcion of the Magazine
     * @param year the publish year of the Magazine
     */
    public void addMagazine(String name, String description, int year){
        Magazine magazine = new Magazine(name,description,year);
        publications[publicationCount] = magazine;
        publicationCount++;
    }

    /**
     * Method that returs all the publications
     * @return the list of all publications
     */
    public List<Publication> listAll(){
        List<Publication> out = new ArrayList<>();
        if(publicationCount > 0){
            out.addAll(Arrays.asList(publications).subList(0, publicationCount));
        }
        return out;
    }

    /**
     * Method that filter the publications by a part of the title
     *
     * @param partialTitle the part of the title
     *
     * @return the publications that contains the part of the title
     */
    public List<Publication> searchByTitle(String partialTitle){
        List<Publication> out = new ArrayList<>();
        for(int i = 0; i <= publicationCount; i++){
            if(publications[i].getName().contains(partialTitle)){
                out.add(publications[i]);
            }
        }
        return out;
    }

    /**
     * Methot that filter the publications by the publish year
     *
     * @param year the year
     *
     * @return the number of publications that were published in that year
     */
    public int searchByYear(int year){
        int publicationCount = 0;
        for(int i = 0; i <= publicationCount; i++){
            if(publications[i].getYear() == year){
                publicationCount++;
            }
        }
        return publicationCount;
    }

    /**
     * Save the data of the library
     */
    public void saveData(){
        new FileUtils().writeObjects(Arrays.asList(publications),"libreria.txt");
    }

    /**
     * replace the data whith the data in a plain text file
     */
    public void loadData(){
        publications = new FileUtils().readObjects("libreria.txt");
    }
}
