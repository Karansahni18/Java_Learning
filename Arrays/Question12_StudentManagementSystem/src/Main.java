import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String[] names = {"Karan", "Rahul", "Ayush", "Jalaj", "Ayushi",
                "Ankit", "Priya", "Rohan", "Neha", "Simran"};

        int[] marks = {85, 70, 92, 65, 88, 91, 77, 81, 69, 95};

        displayStudents(names, marks);
        calculateStatistics(names, marks);
        searchStudent(names,marks);
        updateMarks(names,marks);
        displayStudents(names,marks);
        displayGrades(names, marks);
        secondHighest(names, marks);
        findFrequency(names, marks);
        findDuplicateMarks(names, marks);
        System.out.println(Arrays.toString(marks));
        leftRotate(marks, 1);
        System.out.println(Arrays.toString(marks));
        int [] copy = copyArray(marks);
        System.out.println(Arrays.toString(copy));
        sortStudentsByMarks(names, marks);

    }

    public static void displayStudents(String[] names, int[] marks) {

        for(int i = 0; i < names.length; i++) {
            System.out.printf("%d. %s - %d%n", i + 1, names[i], marks[i]);
        }
    }

    public static void calculateStatistics(String[] names, int[] marks) {

        int highestMark = Integer.MIN_VALUE;
        int lowestMark = Integer.MAX_VALUE;
        int sum = 0;
        int passedStudents = 0;
        int failedStudents = 0;

        for(int i = 0; i < marks.length; i++) {

            if(marks[i] > highestMark) {
                highestMark = marks[i];
            }

            if(marks[i] < lowestMark) {
                lowestMark = marks[i];
            }

            sum += marks[i];

            if(marks[i] >= 40) {
                passedStudents++;
            } else {
                failedStudents++;
            }
        }
        double average = (double) sum/marks.length;
        System.out.printf("Highest Mark: %d%n", highestMark);
        System.out.printf("Lowest Mark: %d%n", lowestMark);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.printf("Passed Students: %d%n", passedStudents);
        System.out.printf("Failed Students: %d%n", failedStudents);
    }

    public static void searchStudent(String[] names, int[] marks) {

        Scanner scanner =  new Scanner(System.in);
        System.out.println("Enter Student Name : ");
        String target = scanner.nextLine();
        boolean found = false;

        for(int i = 0; i < names.length; i++) {
            if(names[i].equalsIgnoreCase(target)) {
                System.out.println("Student Found");
                System.out.printf("Name  : %s%n", names[i]);
                System.out.printf("Marks : %d%n", marks[i]);
                found = true;
                break;
            }
        }

        if(!found) {
            System.out.println("Student Not Found");
        }

    }

    public static void updateMarks(String[] names, int[] marks) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Student Name : ");
        String target = scanner.nextLine();
        System.out.println("Enter Marks to update: ");
        int updatedMarks = scanner.nextInt();

        for(int i = 0; i < names.length; i++) {
            if(names[i].equalsIgnoreCase(target)) {
                marks[i] = updatedMarks;
                System.out.println("Marks Updated Successfully");
                break;
            }
        }
    }

    public static void displayGrades(String[] names, int[] marks) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Student Name : ");
        String target = scanner.nextLine();

        for(int i = 0; i < names.length; i++) {
            if(names[i].equalsIgnoreCase(target)) {
                System.out.printf("Name  : %s%n", names[i]);
                System.out.printf("Marks : %d%n", marks[i]);
                String grade = marks[i] > 90 ? "A+" : marks[i] > 80 ? "A"
                        : marks[i] > 70 ? "B" : marks[i] > 60
                        ? "C" : marks[i] > 40 ? "D" : "Fail";
                System.out.printf("Grade : %s%n", grade);
            }
        }
    }

    public static void secondHighest(String[] names, int[] marks) {

        int highestMark = Integer.MIN_VALUE;
        int lowestMark = Integer.MAX_VALUE;
        int secondHighest = Integer.MIN_VALUE;
        int secondLowest = Integer.MAX_VALUE;

        for(int i = 0; i < names.length; i++) {
            if (marks[i] > highestMark) {

                secondHighest = highestMark;
                highestMark = marks[i];

            } else if (marks[i] > secondHighest
                    && marks[i] < highestMark) {

                secondHighest = marks[i];
            }

            if (marks[i] < lowestMark) {

                secondLowest = lowestMark;
                lowestMark = marks[i];

            } else if (marks[i] < secondLowest
                    && marks[i] > lowestMark) {

                secondLowest = marks[i];
            }
        }
        System.out.printf("Highest Mark: %d%n", highestMark);
        System.out.printf("Lowest Mark: %d%n", lowestMark);
        System.out.printf("Second Highest: %d%n", secondHighest);
        System.out.printf("Second Lowest: %d%n", secondLowest);
    }

    public static void findFrequency(String[] names, int[] marks) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Marks you want to find frequency of :");
        int marksScored = scanner.nextInt();
        for(int i = 0; i < marks.length; i++) {

            boolean alreadyCounted = false;

            for(int j = 0; j < i; j++) {
                if(marksScored == marks[j]) {
                    alreadyCounted = true;
                    break;
                }
            }

            if(alreadyCounted) {
                continue;
            }

            int frequencyFound = 0;

            for(int j = 0; j < marks.length; j++) {
                if(marks[j] == marksScored) {
                    frequencyFound++;
                }
            }
            System.out.printf("Number of students scored %d : %d%n",marksScored, frequencyFound);
        }
    }

    public static void findDuplicateMarks(String[] names, int[] marks) {

        for(int i = 0; i < marks.length; i++) {

            boolean alreadyCounted = false;

            for(int j = 0; j < i; j++) {
                if(marks[j] == marks[i]) {
                    alreadyCounted = true;
                    break;
                }
            }
            if(alreadyCounted) {
                continue;
            }

            boolean duplicate = false;
            for(int j = i + 1; j < marks.length; j++) {
                if(marks[j] == marks[i]) {
                    duplicate = true;
                    break;
                }
            }
            if(duplicate) {
                System.out.printf("Duplicate Marks: %d%n", marks[i]);
            }
        }
    }

    public static void leftRotate(int[] marks) {
        int first = marks[0];

        for(int i = 0; i < marks.length - 1; i++) {
            marks[i] = marks[i + 1];
        }
        marks[marks.length - 1] = first;
    }

    public static void leftRotate(int[] marks, int k) {
        k = k % marks.length;
        int last = marks[marks.length - 1];
        for(int i = 0; i < k; i++) {
            leftRotate(marks);
        }
    }

    public static int[] copyArray(int[] marks) {

        int[] copy = new int[marks.length];
        for(int i = 0; i < marks.length; i++) {
            copy[i] = marks[i];
        }

        return copy;
    }

    public static void sortStudentsByMarks(String[] names, int[] marks) {

        for(int i = 0; i < marks.length - 1; i++) {
            boolean swapped = false;
            for(int j = 0; j < marks.length - 1; j++) {

                if(marks[j ] < marks[j + 1] ) {
                    int temp = marks[j];
                    marks[j] = marks[j + 1];
                    marks[j + 1] = temp;
                    String temp2 =  names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = temp2;
                    swapped = true;
                }
            }

            if(!swapped) break;

        }

        System.out.println(Arrays.toString(names));
        System.out.println(Arrays.toString(marks));
    }
}
