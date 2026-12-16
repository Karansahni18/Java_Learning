import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();
        queue.offer("Alice");
        queue.offer("Bob");
        queue.offer("Carol");
        queue.offer("David");
        System.out.println(queue);
        System.out.println();
        String s = queue.peek();
        System.out.println(s);
        System.out.println();
        System.out.println("Served : " +  queue.poll());
        System.out.println(queue);
        System.out.println();
        printFront(queue);
        System.out.println();
        clearQueue(queue);
        System.out.println(queue);
        System.out.println();

        LinkedList<String> queue1 = new LinkedList<>();
        queue1.offer("Alice");
        queue1.offer("Bob");
        queue1.offer("Carol");
        queue1.offer("David");

        LinkedList<String> queue2 = new LinkedList<>();
        System.out.println("Source Queue : " + queue1);
        System.out.println("Destination Queue : " + queue2);
        copyQueue(queue1, queue2);
        System.out.println();
        System.out.println(containsCustomer(queue2 , "David"));
        System.out.println();
        printReverseQueue(queue2);
    }

    public static void printFront(LinkedList<String> queue) {

        if(queue.isEmpty()) {
            System.out.println("Queue Empty");
        } else {
            System.out.println("Front : " + queue.peek());
        }
    }

    public static void clearQueue(LinkedList<String> queue) {

        while(!queue.isEmpty()) {
            System.out.println("Removed : " + queue.poll());
        }
    }

    public static void copyQueue(LinkedList<String> source ,
                                 LinkedList<String> destination) {

        if(!destination.isEmpty()) {
            clearQueue(destination);
        }

        for(int i = 0; i < source.size(); i++) {
            destination.offer(source.get(i));
        }

        System.out.println("Destination Queue : " + destination);
    }

    public static boolean containsCustomer(LinkedList<String> queue, String customer) {

        for(String s : queue) {
            if(s.equals(customer)) {
                return true;
            }
        }

        return false;
    }

    public static void printReverseQueue(LinkedList<String> queue) {

        for(int i = queue.size() - 1; i >= 0; i--) {

            System.out.println(queue.get(i));
        }
    }
}
