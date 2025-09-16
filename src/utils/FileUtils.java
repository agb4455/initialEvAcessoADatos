package utils;

import model.Book;
import model.Magazine;
import model.Publication;

import java.io.*;
import java.util.List;
import java.util.LinkedList;


/**
 * A utility class to read/write text lines from/to a text file
 */
public class FileUtils {
    public void writeObjects(List<Serializable> objets, String fileName){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName));
            for(Serializable object: objets){
                oos.writeObject(object);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Publication[] readObjects(String fileName){
        Publication [] pb = new Publication [100];
        int countpb = 0;
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName));
            while(true){
                try {
                    Object o = ois.readObject();
                    if(o != null) {
                        if (o instanceof Book) {
                            pb[countpb] = (Book) o;
                        } else if (o instanceof Magazine) {
                            pb[countpb] = (Magazine) o;
                        } else {
                            throw new IllegalStateException("No deberia haber llegado");
                        }
                    }
                }catch (EOFException e){
                    break;
                }
            }
        } catch (ClassNotFoundException | IOException ex) {
            throw new RuntimeException(ex);
        }
        return pb;
    }
}


