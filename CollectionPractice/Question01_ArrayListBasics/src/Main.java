import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();
        students.add("Aman");
        students.add("Rahul");
        students.add("Priya");
        students.add("Sneha");
        students.add("Rohan");

        printArrayList(students);
        System.out.println("-".repeat(20));
        printArrayListUsingEnhanced(students);
        System.out.println("-".repeat(20));
        printArrayListDetails(students);
        System.out.println("-".repeat(20));
        int n = students.indexOf("Rahul");
        students.set(n , "Karan");
        printArrayList(students);
        System.out.println("-".repeat(20));
        System.out.println("Enter a student's name :");
        String name = scanner.nextLine();
        boolean contains = students.contains(name);
        if (contains) {
            System.out.println("Student Found");
            System.out.printf("Index of %s : %d%n" , name , students.indexOf(name));
        } else {
            System.out.println("Student Not Found");
            System.out.println("Index of " + name + " -1");
        }

        System.out.println(students.reversed());
        printReverseArray(students);



    }

    public static void printArrayList(ArrayList<String> arrayList) {

        for(int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }
    }

    public static void printArrayListUsingEnhanced(ArrayList<String> arrayList) {

        for(String list : arrayList) {
            System.out.println(list);
        }
    }

    public static void printArrayListDetails(ArrayList<String> arrayList) {

        System.out.println("First Student : " + arrayList.getFirst());
        System.out.println("Last Student : " + arrayList.getLast());
        System.out.println("Total Student : " + arrayList.size());
        System.out.println("Another Way");
        System.out.println("First Student : " + arrayList.get(0));
        System.out.println("Last Student : " + arrayList.get(arrayList.size() - 1));
    }

    public static void printReverseArray(ArrayList<String> arrayList) {
        for(int i = arrayList.size() - 1; i >= 0; i--) {
            System.out.println(arrayList.get(i));
        }
    }
}
