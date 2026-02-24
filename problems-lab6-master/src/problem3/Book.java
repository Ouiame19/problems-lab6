package problem3;

public class Book extends Document {
    protected String author;
    protected int nbrPages;

    public Book(String title, String author, int nbrPages) {
        super(title);
        this.author = author;
        this.nbrPages = nbrPages;
    }

    public String getAuthor() { return author; }
    public int getNbrPages() { return nbrPages; }
    public void setAuthor(String author) { this.author = author; }
    public void setNbrPages(int nbrPages) { this.nbrPages = nbrPages; }

    @Override
    public String toString() {
        return "Book      " + super.toString() + " | Author: " + author + " | Pages: " + nbrPages;
    }
}
