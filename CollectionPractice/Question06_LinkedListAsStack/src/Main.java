import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        LinkedList<String> stack = new LinkedList<>();

        stack.push("JavaScript");
        stack.push("Python");
        stack.push("SQL");
        stack.push("Java");
        printStack(stack);

        System.out.println();
        String s = stack.peek();
        System.out.println(s);
        String s1 = stack.pop();
        System.out.printf("Removed : %s%n", s1);
        printStack(stack);
        System.out.println();
        printTop(stack);
        System.out.println();
        System.out.println(stack.size());
        System.out.println();
        clearStack(stack);
        printStack(stack);
        System.out.println();

        LinkedList<String> stack1 = new LinkedList<>();

        stack1.push("JavaScript");
        stack1.push("Python");
        stack1.push("SQL");
        stack1.push("Java");
        printStack(stack1);
        LinkedList<String> stack2 = new LinkedList<>();
        System.out.println();
        copyStack(stack1, stack2);
        System.out.println();
        printStack(stack1);
        System.out.println();
        reversePrint(stack1);
        System.out.println();
        reversePrint2(stack1);

    }

    public static void printStack(LinkedList<String> stack) {

        for (String s : stack) {
            System.out.println(s);
        }
    }

    public static void printTop(LinkedList<String> stack) {

        if(stack.isEmpty()) {
            System.out.println("Stack Empty");
        } else {
            System.out.printf("Top : %s%n" , stack.peek());
        }
    }

    public static void clearStack(LinkedList<String> stack) {

        while(!stack.isEmpty()) {
            System.out.printf("Removed %s%n" , stack.pop());
        }
    }

    public static void copyStack(LinkedList<String> stack1, LinkedList<String> stack2) {

        stack2.clear();
        for(int i = stack1.size() - 1; i >= 0; i--) {
            stack2.push(stack1.get(i));
        }

        printStack(stack2);
    }

    public static boolean containsBook(LinkedList<String> stack, String book) {
        for(String s : stack) {
            if(s.equals(book)) {
                return true;
            }
        }
        return false;
    }

    public static void reversePrint(LinkedList<String> stack) {
        LinkedList<String> stack1 = new LinkedList<>();
        for(String ignored : stack) {
            stack1.push(ignored);
        }
        for(String s : stack1) {
            System.out.println(s);
        }
    }

    public static void reversePrint2(LinkedList<String> stack) {

        for(int i = stack.size() - 1; i >= 0; i--) {
            System.out.println(stack.get(i));
        }
    }
}
