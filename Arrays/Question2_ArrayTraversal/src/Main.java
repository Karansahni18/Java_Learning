public class Main {

    public static void main(String[] args) {

        int[] marks = {78 , 85 , 92 , 75, 88};

        int sum = 0;
        int count = 0;
        int highestMark = Integer.MIN_VALUE;
        int lowestMark = Integer.MAX_VALUE;
        int counter = 0;
        int evenMarks = 0;
        int oddMarks = 0;
        for (int mark = 0; mark < marks.length; mark++) {
            sum += marks[mark];
            count++;
            System.out.println("Student " + (mark + 1) + " : " + marks[mark] );
            if(marks[mark] > highestMark) {
                highestMark = marks[mark];
            }

            if(marks[mark] < lowestMark) {
                lowestMark = marks[mark];
            }

            if(marks[mark] >= 80) {
                counter++;
            }

            if(marks[mark] % 2 == 0) {
                evenMarks++;
            } else {
                oddMarks++;
            }
        }

        System.out.println("Total Marks : " + sum);
        System.out.printf("Average : %.2f%n" , (double) sum/count);
        System.out.println("Highest Mark : " + highestMark);
        System.out.println("Lowest Mark : " + lowestMark);
        System.out.println("Student Scored 80+ : " + counter);
        System.out.println("Odd Marks : " + oddMarks);
        System.out.println("Even Marks : " + evenMarks);
    }
}
