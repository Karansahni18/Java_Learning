public class Main {

    public static void main(String[] args) {

        Library library = new Library("Central Library");

        Library.Book book1 = library.new Book("Java Programming");
        Library.Book book2 = library.new Book("Data Structures");
        Library.Book book3 = library.new Book("Operating Systems");

        book1.displayTitle();
        book2.displayTitle();
        book3.displayTitle();
    }
}

class Library {

    private String libraryName;
    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    void displayLibraryName() {
        System.out.printf("Library: %s%n" , libraryName);
    }

    class Book {

        private String title;

        public  Book(String title) {
            this.title = title;
        }

        void displayTitle() {
            displayLibraryName();
            System.out.printf("Book: %s%n", title);
        }
    }
}