package problem3;

import java.util.ArrayList;

public class Library {
    private int capacity;
    private ArrayList<Document> documents;

    public Library(int capacity) {
        this.capacity = capacity;
        this.documents = new ArrayList<Document>();
    }

    public boolean add(Document doc) {
        if (documents.size() >= capacity) {
            System.out.println("Library is full. Cannot add: " + doc.getTitle());
            return false;
        }
        documents.add(doc);
        return true;
    }

    public boolean delete(Document doc) {
        if (documents.remove(doc)) {
            return true;
        }
        System.out.println("Document not found: " + doc.getTitle());
        return false;
    }

    public Document document(int numRec) {
        for (Document d : documents) {
            if (d.getNumRec() == numRec) {
                return d;
            }
        }
        return null;
    }

    public void displayDocuments() {
        if (documents.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        System.out.println("=== Library Documents (" + documents.size() + "/" + capacity + ") ===");
        for (Document d : documents) {
            System.out.println("  " + d);
        }
        System.out.println("==========================================");
    }

    public void displayAuthors() {
        System.out.println("=== Authors in Library ===");
        boolean found = false;
        for (Document d : documents) {
            if (d instanceof Book) {
                System.out.println("  " + ((Book) d).getAuthor() + "  ->  " + d.getTitle());
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No authored works found.");
        }
        System.out.println("==========================");
    }

    public int getCapacity() { return capacity; }
    public int getSize() { return documents.size(); }
}
