public class Book extends LibraryItem {

    private String author;

    public Book(String title, int id, String author) {
        super(title, id);
        this.author = author;
    }

    // Overriding
    @Override
    public void displayInfo() {
        System.out.println(
            "Book: " + getTitle() +
            " Author: " + author
        );
    }
}
    
