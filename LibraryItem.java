public class LibraryItem {

    private String title;
    private int id;

    public LibraryItem(String title, int id) {
        this.title = title;
        this.id = id;
    }

    // Getter
    public String getTitle() {
        return title;
    }

    // Setter
    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    // Method
    public void displayInfo() {
        System.out.println("Title: " + title);
    }

    // Overloading
    public void displayInfo(boolean detailed) {

        if(detailed) {
            System.out.println("Title: " + title + " ID: " + id);
        } else {
            displayInfo();
        }
    }
}