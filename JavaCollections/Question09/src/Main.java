import java.util.Deque;
import java.util.LinkedList;
import java.util.ListIterator;

public class Main {

    public static void main(String[] args) {

        Deque<String> history = new LinkedList<>();

        history.add("google.com");
        history.add("github.com");
        history.add("stackoverflow.com");
        history.add("leetcode.com");

        processHistory(history);
    }

    public static void processHistory(Deque<String> history) {

        history.addFirst("openai.com");
        history.addLast("youtube.com");

        history.removeFirst();
        history.removeLast();

        System.out.println(history.getFirst());
        System.out.println(history.getLast());

        if(history instanceof LinkedList) {
            LinkedList<String> listHistory = (LinkedList<String>) history;
            ListIterator<String> listIterator = listHistory.listIterator
                    (listHistory.size());
            while (listIterator.hasPrevious()) {
                System.out.println(listIterator.previous());
            }
        }

//        ListIterator<String> iterator = listHistory.listIterator()
    }
}
