public class Main {

    public static void main(String[] args) {

        Book book1 = new Book("Clean Code");
        Book book2 = new Book("Effective Java");

        System.out.println("Before swap:");
        book1.display();
        book2.display();

        System.out.println();

        swapBooks(book1, book2);

        System.out.println();

        System.out.println("After swap:");
        book1.display();
        book2.display();
    }

    public static void swapBooks(Book first, Book second) {

        Book temp = first;
        first = second;
        second = temp;

        System.out.println("Inside swap:");
        first.display();
        second.display();
    }
}