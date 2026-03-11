package tp02.exo1;

public class Main {
    public static void main(String[] args) {
        // create library
        Library library = new Library(10);

        // add some documents
        Document document1 = new Document(1, "Titre du document 1");
        Document document2 = new Document(2, "Titre du document 2");
        Book book1 = new Book(3, "Titre du livre 1", "Auteur du livre 1", 300);
        Book book2 = new Book(4, "Titre du livre 2", "Auteur du livre 2", 250);
        Novel novel1 = new Novel(5, "Titre du roman 1", "Auteur du roman 1",
                200, Prize.PULITZER);
        Novel novel2 = new Novel(6, "Titre du roman 2", "Auteur du roman 2", 150, Prize.GONCOURT);
        Dictionary dictionary1 = new Dictionary(7, "Titre du dictionnaire 1", Language.ENGLISH);
        Dictionary dictionary2 = new Dictionary(8, "Titre du dictionnaire 2", Language.FRENCH);
        TextBook textbook1 = new TextBook(9, "Titre du manuel 1", "Auteur du manuel 1", 500, Level.COLLEGE);
        TextBook textbook2 = new TextBook(10, "Titre du manuel 2", "Auteur du manuel 2", 600, Level.UNIVERSITY);

        try {
            library.addDocument(document1);
            library.addDocument(document2);
            library.addDocument(book1);
            library.addDocument(book2);
            library.addDocument(novel1);
            library.addDocument(novel2);
            library.addDocument(dictionary1);
            library.addDocument(dictionary2);
            library.addDocument(textbook1);
            library.addDocument(textbook2);
        } catch (DocumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(library);

        // rechercher un livre par auteur
        Document[] booksByAuthor = library.searchByAuthor("Auteur");
        if (booksByAuthor != null) {
            for (Document d : booksByAuthor) {
                System.out.println(">>" + d.toString());
            }
        } else {
            System.out.println(">> None");
        }

// rechercher un document par titre
        Document[] documentsByTitle = library.searchByTitle("Titre");
        if (documentsByTitle != null) {
            for (Document d : documentsByTitle) {
                System.out.println(">>" + d.toString());
            }
        } else {
            System.out.println(">> None");
        }

// supprimer un document
        try {
            library.removeDocument(novel1.getNumber());
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

// afficher les documents de la bibliothèque
        System.out.println(library);

    }
}
