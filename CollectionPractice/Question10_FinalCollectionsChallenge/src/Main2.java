import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Main2 {

    public static void main(String[] args) {

        LinkedList<String> stack = new LinkedList<>(List.of("Google" ,
                "YouTube" , "GitHub" , "LeetCode"));


        System.out.println(stack);
        visitPage(stack , "Facebook");
        System.out.println();
        System.out.println(stack);
        System.out.println();
        goBack(stack);
        System.out.println();
        currentPage(stack);
        System.out.println();
//        clearHistory(stack);
//        System.out.println();
        printHistory(stack);

    }

    public static void visitPage(LinkedList<String> history , String page) {

        history.push(page);
    }
    public static void goBack(LinkedList<String> history) {

        if(history.isEmpty()) {
            return;
        }

//        Iterator<String> iterator = history.iterator();
//        while(iterator.hasNext()) {
//            String next = iterator.next();
//            System.out.println("Visited : " + next);
//            iterator.remove();
//        }
        String page = history.pop();
        System.out.println("Leaving page: " + page);
    }

    public static void currentPage(LinkedList<String> history) {

        if(history.isEmpty()) {
            return;
        }

        String page = history.peek();
        System.out.println("Current page: " + page);
    }

    public static void clearHistory(LinkedList<String> history) {

        while(!history.isEmpty()) {
            String page = history.pop();
            System.out.println("Clearing : " + page);
        }
    }

    public static void printHistory(LinkedList<String> history) {

//        for(int i = history.size() - 1; i >= 0; i--) {
//            System.out.println(history.get(i));
//        }

        Iterator<String> iterator = history.iterator();

        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }

//        for(String page : history) {
//            System.out.println(page);
//        }

    }
}
