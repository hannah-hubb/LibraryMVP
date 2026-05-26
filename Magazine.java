public class Magazine extends LibraryItem {

    private int issueNumber;

    public Magazine(String title, int id, int issueNumber) {
        super(title, id);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println(
            "Magazine: " + getTitle() +
            " Issue: " + issueNumber
        );
    }
}