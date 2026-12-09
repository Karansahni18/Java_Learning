public class Book {

    String title;
    String author;
    boolean isIssued;

    void issueBook() {
        if(!isIssued) {
            System.out.println("Book issued successfully.");
            isIssued = true;
        } else {
            System.out.println("Book already issued.");
        }
    }

    void returnBook() {

        if(isIssued) {
            System.out.println("Book returned successfully.");
            isIssued = false;
        } else {
            System.out.println("Book is already available.");
        }
    }

    void displayBook() {

        System.out.println("Book Details");
        System.out.println();

        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.println("Issued  : " + isIssued);
    }
}
