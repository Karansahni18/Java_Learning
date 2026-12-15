public class Main {

    public static void main(String[] args) {

        int[] marks = {78,85,92,67,88};
        System.out.println("First Mark : " + marks[0]);

        System.out.println("Last Mark : " + marks[marks.length - 1]);

        System.out.println("Total students : " + marks.length);
        marks[3] = 75;
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        String[] subjects = {"Java" , "SQL" , "Python" , "Spring"};
        System.out.println("Favorite Subject : " + subjects[0]);
        System.out.println("Last Subject : " + subjects[subjects.length - 1]);
    }
}
