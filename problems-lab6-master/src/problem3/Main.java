package problem3;

import java.util.Scanner;

public class Main {

    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter library capacity (max number of documents): ");
        int n = scan.nextInt();
        scan.nextLine();

        Library library = new Library(n);

        library.add(new Novel("The Great Gatsby", "F. Scott Fitzgerald", 180, 12.99));
        library.add(new Magazine("National Geographic", "March", 2024));

        System.out.println("\nLibrary created with capacity " + n + " and initialized with 2 documents.");

        int choice = -1;
        while (choice != 0) {
            printMenu();
            System.out.print("Your choice: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    library.displayDocuments();
                    break;
                case 2:
                    addDocument(library);
                    break;
                case 3:
                    deleteDocument(library);
                    break;
                case 4:
                    searchDocument(library);
                    break;
                case 5:
                    library.displayAuthors();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║       LIBRARY MENU           ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Display all documents    ║");
        System.out.println("║  2. Add a document           ║");
        System.out.println("║  3. Delete a document        ║");
        System.out.println("║  4. Search by record number  ║");
        System.out.println("║  5. Display all authors      ║");
        System.out.println("║  0. Exit                     ║");
        System.out.println("╚══════════════════════════════╝");
    }

    static void addDocument(Library library) {
        System.out.println("\nDocument type:");
        System.out.println("  1. Novel");
        System.out.println("  2. Textbook");
        System.out.println("  3. Magazine");
        System.out.println("  4. Dictionary");
        System.out.print("Choose type: ");
        int type = scan.nextInt();
        scan.nextLine();

        System.out.print("Title: ");
        String title = scan.nextLine();

        Document doc = null;

        switch (type) {
            case 1:
                System.out.print("Author: ");
                String novelAuthor = scan.nextLine();
                System.out.print("Number of pages: ");
                int novelPages = scan.nextInt();
                System.out.print("Price: ");
                double price = scan.nextDouble();
                scan.nextLine();
                doc = new Novel(title, novelAuthor, novelPages, price);
                break;
            case 2:
                System.out.print("Author: ");
                String tbAuthor = scan.nextLine();
                System.out.print("Number of pages: ");
                int tbPages = scan.nextInt();
                scan.nextLine();
                System.out.print("Level: ");
                String level = scan.nextLine();
                doc = new Textbook(title, tbAuthor, tbPages, level);
                break;
            case 3:
                System.out.print("Month: ");
                String month = scan.nextLine();
                System.out.print("Year: ");
                int year = scan.nextInt();
                scan.nextLine();
                doc = new Magazine(title, month, year);
                break;
            case 4:
                System.out.print("Language: ");
                String lang = scan.nextLine();
                doc = new Dictionary(title, lang);
                break;
            default:
                System.out.println("Invalid type.");
                return;
        }

        if (library.add(doc)) {
            System.out.println("Document added successfully: " + doc);
        }
    }

    static void deleteDocument(Library library) {
        System.out.print("Enter the record number (#numRec) of the document to delete: ");
        int numRec = scan.nextInt();
        scan.nextLine();

        Document doc = library.document(numRec);
        if (doc == null) {
            System.out.println("No document found with record number " + numRec + ".");
            return;
        }
        if (library.delete(doc)) {
            System.out.println("Deleted: " + doc);
        }
    }

    static void searchDocument(Library library) {
        System.out.print("Enter the record number (#numRec) to search: ");
        int numRec = scan.nextInt();
        scan.nextLine();

        Document doc = library.document(numRec);
        if (doc != null) {
            System.out.println("Found: " + doc);
        } else {
            System.out.println("No document found with record number " + numRec + ".");
        }
    }
}
