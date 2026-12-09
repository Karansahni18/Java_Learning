public class Main {

    public static void main(String[] args) {


        Library library = new Library();
        library.libraryName = "Central Library";

        Book book = new Book();
        book.title = "Clean Code";
        book.author = "Robert C. Martin";

        library.book = book;

        library.displayLibrary();

        System.out.println();
//
        book.issueBook();
//
        System.out.println();
//
        library.displayLibrary();
//
        System.out.println();
//
        book.issueBook();
//
        System.out.println();
//
        book.returnBook();
//
        System.out.println();
//
        library.displayLibrary();


    }
}
