public class Main {

    public static void main(String[] args) {

        Book book1 = new Book("Clean Code", "Robert Martin");
        Book book2 = new Book("Clean Code", "Robert Martin");
        Book book3 = new Book("Effective Java", "Joshua Bloch");

        System.out.println(book1.equals(book2));
        System.out.println(book1.hashCode() == book2.hashCode());

        System.out.println();

        System.out.println(book1.equals(book3));
        System.out.println(book1.hashCode() == book3.hashCode());
        System.out.println(book1.hashCode());
        System.out.println(book2.hashCode());
        System.out.println(book3.hashCode());
    }
}