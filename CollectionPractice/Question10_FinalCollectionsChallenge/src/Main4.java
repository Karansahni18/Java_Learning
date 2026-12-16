import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Main4 {

    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>(List.of("Java" ,
                "Python" , "C++"));
        books.add("SQL");
        books.add(3 , "JavaScript");
        System.out.println(books);
        replaceBook(books , "C++" , "Swift");
        System.out.println(books);
        removeBookStartWith(books , 'P');
        System.out.println(books);
        insertBookBefore(books , "Swift" , "Python");
        System.out.println(books);
        printForward(books);
        System.out.println();
        printBackward(books);
    }

    public static void replaceBook(List<String> books , String oldBook ,
                                   String newBook) {

        if(books.isEmpty()) {
            System.out.println("Library is Empty");
            return;
        }
//        int n = books.indexOf(oldBook);
//        books.set(n , newBook);


        ListIterator<String> iterator = books.listIterator();
        while(iterator.hasNext()) {
            String currentBook = iterator.next();
            if(currentBook.equals(oldBook)) {
                iterator.set(newBook);
            }
        }
    }

    public static void removeBookStartWith(List<String> books , char ch) {

        Iterator<String> iterator = books.iterator();
        while ((iterator.hasNext())) {
            if(iterator.next().charAt(0) == ch) {
                iterator.remove();
            }

//            if(iterator.next().startsWith(String.valueOf(ch))) {
//                iterator.remove();
//            }
        }
    }

    public static void insertBookBefore(List<String> books , String targetBook ,
                                        String newBook) {

        ListIterator<String> iterator = books.listIterator();
        while(iterator.hasNext()) {
            String currentBook = iterator.next();
            if(currentBook.equals(targetBook)) {
                iterator.previous();
                iterator.add(newBook);
                iterator.next();
            }
        }
    }

    public static void printForward(List<String> books) {

        Iterator<String> iterator = books.iterator();
        while(iterator.hasNext()) {
            String currentBook = iterator.next();
            System.out.println(currentBook);
        }
    }

    public static void printBackward(List<String> books) {

        ListIterator<String> iterator = books.listIterator(books.size());
        while(iterator.hasPrevious()) {
            String currentBook = iterator.previous();
            System.out.println(currentBook);
        }
    }
}
