public class Library {

    String libraryName;
    Book book;

    void displayLibrary(){
        System.out.println("Library : " + libraryName);
        System.out.println();
        if (book != null) {
            book.displayBook();
        } else {
            System.out.println("No book assigned.");
        }
    }
}
