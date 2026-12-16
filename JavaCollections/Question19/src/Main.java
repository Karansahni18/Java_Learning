import java.util.Comparator;
import java.util.PriorityQueue;

public class Main {

    public static void main(String[] args) {

        Comparator<Task> c1 = Comparator.comparingInt(Task::getPriority).
                thenComparingLong(Task::getTimestamp).
                thenComparingInt(Task::getId);
        PriorityQueue<Task> priorityQueue = new PriorityQueue<>(c1);
        priorityQueue.offer(new Task(101,"Backup", 2 , 500));
        priorityQueue.offer(new Task(102,"Payment", 1 , 800));
        priorityQueue.offer(new Task(103,"Email", 1 , 600));
        priorityQueue.offer(new Task(104,"Report", 2 , 300));
        priorityQueue.offer(new Task(105,"Cleanup", 3 , 100));

        while(!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll().getId());
        }
    }
}

class Task {
    private final int id;
    private final String name;
    private final int priority;
    private final long timestamp;

    Task(int id, String name, int priority, long timestamp) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Id: " + getId();
    }
}