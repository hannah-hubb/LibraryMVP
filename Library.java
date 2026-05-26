public class Library {

    private LibraryItem[] items = new LibraryItem[10];

    private int count = 0;

    public void addItem(LibraryItem item) {

        items[count] = item;

        count++;
    }

    public void showItems() {

        for(int i = 0; i < count; i++) {

            items[i].displayInfo();
        }
    }
}