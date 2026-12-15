public class Main {

    public static void main(String[] args) {

//        int[] marks = {78,85,92,75,88,95,67,90};
//        int[] marks = {95,95,80,70};
        int[] marks = {40,40,40,40};
//        int[] marks = {50};

        int highestMark = Integer.MIN_VALUE;
        int secondHighestMark = Integer.MIN_VALUE;
        int lowestMark = Integer.MAX_VALUE;
        int secondLowestMark = Integer.MAX_VALUE;

        for(int i =0; i < marks.length; i++) {

            if (marks[i] > highestMark) {

                secondHighestMark = highestMark;
                highestMark = marks[i];

            } else if (marks[i] > secondHighestMark
                    && marks[i] < highestMark) {

                secondHighestMark = marks[i];
            }

            if (marks[i] < lowestMark) {

                secondLowestMark = lowestMark;
                lowestMark = marks[i];

            } else if (marks[i] < secondLowestMark
                    && marks[i] > lowestMark) {

                secondLowestMark = marks[i];
            }
        }

        System.out.println("Highest Mark : " + highestMark);

        if (secondHighestMark == Integer.MIN_VALUE) {
            System.out.println("Second Highest : Not Available");
        } else {
            System.out.println("Second Highest : " + secondHighestMark);
        }

        System.out.println("Lowest Mark : " + lowestMark);

        if (secondLowestMark == Integer.MAX_VALUE) {
            System.out.println("Second Lowest : Not Available");
        } else {
            System.out.println("Second Lowest : " + secondLowestMark);
        }

    }
}
