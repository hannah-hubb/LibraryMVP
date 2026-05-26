public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book(
                "Java Basics",
                101,
                "John Smith"
        );

        Magazine mag1 = new Magazine(
                "Tech Today",
                201,
                15
        );

        library.addItem(book1);
        library.addItem(mag1);

        library.showItems();

        // Overloading example
        book1.displayInfo(true);
    }
}