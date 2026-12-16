import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {

        Deque<String> deque = new ArrayDeque<>();

        deque.push("A");
        deque.push("B");
        deque.push("C");

        System.out.println(deque.peek());

        System.out.println(deque.pop());
        System.out.println(deque.pop());


        System.out.println(deque);

        deque.clear();

        System.out.println(deque);

        deque.addLast("Task-1");
        deque.addLast("Task-2");
        deque.addLast("Task-3");

        while (!deque.isEmpty()){
            String task = deque.removeFirst();
            System.out.println(task);
        }
    }
}
