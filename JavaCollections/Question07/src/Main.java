import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> history = new LinkedList<>();

        history.add("google.com");
        history.add("github.com");
        history.add("stackoverflow.com");
        history.add("openai.com");

        navigate(history);

    }

    public static void navigate (List<String> history) {

        history.addFirst("youtube.com");
        history.addLast("leetcode.com");

        System.out.println(history);

        history.removeFirst();
        System.out.println(history);
        history.removeLast();
        System.out.println(history);

        System.out.println(history.getFirst());
        System.out.println(history.getLast());
        System.out.println(history);
    }
}
