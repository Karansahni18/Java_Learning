import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>(List.of("Aman" ,
                "Rahul" , "Priya" , "Sneha" , "Rohan" , "Ayush" , "Karan"));

        System.out.println("Enter Student name : ");
//        String name = scanner.nextLine();
        String name = "Karan";

        searchStudent(names, name);
        printStudentIndex(names,name);

        replaceStudent(names,"Rohan" , "Ayushi");
        System.out.println(names);

        removeStudent(names,"Sneha");
        System.out.println(names);

        ArrayList<String> names2 = new ArrayList<>(List.of("Aman","Rahul" ,
                "Aman" , "Sneha" , "Rahul" , "Priya" ));
        printDuplicates(names2);

        countFrequency(names2);

        ArrayList<Integer> numbers = new ArrayList<>(List.of(9,2000,3,-123,5,63,-237,83,946,10));
        findLargestAndSecondLargest(numbers);
    }

    public static boolean searchStudent(ArrayList<String> arrayList , String name) {

        if(arrayList.contains(name)) {
            System.out.println("Student Found");
            return true;
        } else {
            System.out.println("Student Not Found");
            return false;
        }
    }

    public static void printStudentIndex(ArrayList<String> arrayList , String name) {

        System.out.printf("Index of %s : %d%n", name ,   arrayList.indexOf(name));
    }

    public static void replaceStudent(ArrayList<String> arrayList , String name, String newName) {

        if(arrayList.contains(name)) {
            arrayList.set(arrayList.indexOf(name), newName );
        } else {
            System.out.println("Student Not Found");
        }
    }

    public static void removeStudent(ArrayList<String> arrayList , String name) {
        if(searchStudent(arrayList, name)) {
            arrayList.remove(name);
        } else {
            System.out.println("Cannot Remove");
        }
    }

    public static void printDuplicates(ArrayList<String> arrayList) {

        for(int i = 0; i < arrayList.size(); i++) {

            boolean alreadyPrinted = false;

            for(int j = 0; j < i; j++) {
                if(arrayList.get(i).equals(arrayList.get(j))) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if(alreadyPrinted) {
                continue;
            }

            boolean isDuplicated = false;
            for(int j = i + 1; j < arrayList.size(); j++) {
                if(arrayList.get(i).equals(arrayList.get(j))) {
                    isDuplicated = true;
                    break;
                }
            }
            if(isDuplicated) {
                System.out.println(arrayList.get(i));
            }
        }
    }

    public static void countFrequency(ArrayList<String> arrayList) {

        for(int i = 0; i < arrayList.size(); i++) {
            boolean isDuplicated = false;
            for(int j = 0; j < i; j++){
                if(arrayList.get(i).equals(arrayList.get(j))) {
                    isDuplicated = true;
                }
            }
            if(isDuplicated) {
                continue;
            }

            int count = 0;
            for(int j = 0; j < arrayList.size(); j++) {
                if(arrayList.get(i).equals(arrayList.get(j))) {
                    count++;
                }
            }
            System.out.printf("%s = %d%n", arrayList.get(i), count);
        }
    }

    public static void findLargestAndSecondLargest(ArrayList<Integer> arrayList) {


        if(arrayList.isEmpty()) {
            System.out.println("Empty List");
            return;
        }

        int largest = arrayList.getFirst();
        int secondLargest = Integer.MIN_VALUE;

        boolean haveSecondLargest = false;

        for(int i = 1; i < arrayList.size(); i++) {

            if(arrayList.get(i) > largest) {
                secondLargest = largest;
                largest = arrayList.get(i);
                haveSecondLargest = true;
            } else if(arrayList.get(i) > secondLargest && arrayList.get(i) < largest) {
                secondLargest = arrayList.get(i);
                haveSecondLargest = true;
            }
        }

        if(haveSecondLargest) {
            System.out.printf("Largest: %d%n", largest);
            System.out.printf("Second largest: %d%n", secondLargest);
        } else {
            System.out.printf("Largest: %d%n", largest);
            System.out.printf("Second largest does not exist : %d%n", -1);
        }
    }
}
