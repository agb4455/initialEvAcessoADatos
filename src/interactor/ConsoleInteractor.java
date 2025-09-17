package interactor;

import model.Library;
import model.Publication;

import java.util.List;
import java.util.Scanner;

public class ConsoleInteractor {
    private static Library lb;
    private static final Scanner sc = new Scanner(System.in);

    public static final String menu = "Bienvenido a la biblioteca\n" +
            "1) Añadir libro\n" +
            "2) Añadir revista\n" +
            "3) Listar todas las publicaciones\n" +
            "4) Buscar por titulo\n" +
            "5) Buscar por año de publicacion\n" +
            "6) Guardar Datos\n" +
            "7) Cargar Datos\n\n" +
            "0) salir\n\n\n" +
            "> ";

    public ConsoleInteractor(){
        lb = new Library();
    }

    public void play(){
        boolean c = false;
        while(!c){
            int op;
            do {
                System.out.print(menu);
                op = sc.nextInt();
                sc.nextLine();
            }while(op < 0 || op > 7);
            switch (op){
                case 0:
                    System.exit(0);
                    break;

                case 1:
                    addBook();
                    break;

                case 2:
                    addMagazine();
                    break;

                case 3:
                    viewAllPublications();
                    break;

                case 4:
                    searchByTitle();
                    break;

                case 5:
                    searchByYear();
                    break;

                case 6:
                    saveData();
                    break;

                case 7:
                     loadData();
                     break;

                default:
                    throw new IllegalArgumentException("Numero no viable");
            }
        }
    }

    /**
     * Method that add a book in console
     */
    private void addBook() {
        System.out.print("¿En que año se publico el libro?\n> ");
        int year = sc.nextInt();
        sc.nextLine();
        while(year < 0){
            System.out.print("Año no valido\n¿En que año se publico el libro?\n> ");
            year = sc.nextInt();
            sc.nextLine();
        }

        System.out.print("¿Cual es el titulo del libro?\n> ");
        String name = sc.nextLine();

        System.out.print("¿Breve descripcion del libro?\n> ");
        String description = sc.nextLine();

        lb.addBook(name,description,year);
    }

    /**
     * Method that add a magazine in console
     */
    private void addMagazine() {
        System.out.print("¿En que año se publico la revista?\n> ");
        int year = sc.nextInt();
        sc.nextLine();
        while(year < 0){
            System.out.print("Año no valido\n¿En que año se publico la revista?\n> ");
            year = sc.nextInt();
            sc.nextLine();
        }

        System.out.print("¿Cual es el titulo de la revista?\n> ");
        String name = sc.nextLine();

        System.out.print("¿Breve descripcion de la revista?\n> ");
        String description = sc.nextLine();

        lb.addMagazine(name,description,year);
    }

    /**
     * Methot that list all the publications
     */
    public void viewAllPublications(){
        List<Publication> publications = lb.listAll();
        System.out.println("Tipo - nombre - año - descripcion");
        for (Publication p : publications){
            System.out.println(p.toString());
        }
    }

    /**
     * Method that getAllPublications
     */
    public void searchByTitle(){
        System.out.println("Inserte el fragmento del texto para filtrar");
        String fname = sc.nextLine();
        List <Publication> publications = lb.searchByTitle(fname);
        System.out.println("Tipo - nombre - año - descripcion");
        for(Publication p : publications){
            System.out.println(p.toString());
        }
    }

    /**
     * Method that show how many year were published in one year
     */
    public void searchByYear(){
        System.out.print("¿En que año se publico la revista?\n> ");
        int year = sc.nextInt();
        sc.nextLine();
        while(year < 0){
            System.out.print("Año no valido\n¿En que año se publico la revista?\n> ");
            year = sc.nextInt();
        }
        System.out.println("Se han publicado " + lb.searchByYear(year) + " en " + year);
    }

    public void saveData(){
        lb.saveData();
    }

    public void loadData(){
        System.out.println("¿Esta seguro de continuar?, se eliminaran los datos actuales\n(Y/N) > ");
        String op = sc.nextLine();
        while(!op.equalsIgnoreCase("y") && !op.equalsIgnoreCase("N")){
            System.out.println("La opcion no es valida \n(Y/N) > ");
            op = sc.nextLine();
        }
        if(op.equalsIgnoreCase("Y")){
            lb.loadData();
        }
    }
}
