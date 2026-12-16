import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>(List.of(
                "Java",
                "Python",
                "Java",
                "SQL",
                "Python",
                "C++",
                "Java",
                "JavaScript",
                "SQL"
        ));
        printList(books);
        System.out.println();
        removeDuplicates(books);
        printList(books);
    }

    public static void removeDuplicates(List<String> books) {



        for(int i = 0; i < books.size() - 1; i++) {
            String currentBook = books.get(i);
            ListIterator<String> iterator = books.listIterator(i + 1);
            while (iterator.hasNext()) {
                String nextBook = iterator.next();
                if (nextBook.equals(currentBook)) {
                    iterator.remove();
                }
            }
        }

    }

    public static void printList(List<String> books) {
        for(String book : books) {
            System.out.println(book);
        }
    }
}
