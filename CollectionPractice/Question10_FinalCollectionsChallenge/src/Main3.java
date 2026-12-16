import java.util.Iterator;
import java.util.LinkedList;

public class Main3 {

    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();
        System.out.println(queue);
        joinQueue(queue , "Alice");
        joinQueue(queue , "Bob");
        joinQueue(queue , "Charlie");
        joinQueue(queue , "David");
        System.out.println(queue);
        serveCustomer(queue);
        System.out.println(queue);
        nextCustomer(queue);
        System.out.println(queue);
        printQueue(queue);
        System.out.println("Queue Size : " + queueSize(queue));

    }

    public static void joinQueue(LinkedList<String> queue , String customer) {

        queue.offer(customer);
//        queue.offer("Alice");
//        queue.offer("Bob");
//        queue.offer("Charlie");
//        queue.offer("David");
    }

    public static void serveCustomer(LinkedList<String> queue) {

        if(queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        String customer = queue.poll();
        System.out.println("Serving Customer : " + customer);
    }

    public static void nextCustomer(LinkedList<String> queue) {

        if(queue.isEmpty()) {
            return;
        }

        String customer = queue.peek();
        System.out.println("Next Customer : " + customer);
    }

    public static void printQueue(LinkedList<String> queue) {

        Iterator<String> iterator = queue.iterator();
        while(iterator.hasNext()) {
            String customer = iterator.next();
            System.out.println(customer);
        }
    }

    public static int queueSize(LinkedList<String> queue) {

        return queue.size();
    }
}
