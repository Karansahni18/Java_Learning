public class Main {

    public static void main(String[] args) {

        int[] numbers = {10,20,10,30,20,10,40,30};
        int mostFrequentNumber = 0;
        int mostFrequency = Integer.MIN_VALUE;

        int leastFrequentNumber = 0;
        int leastFrequency = Integer.MAX_VALUE;

        for(int i = 0; i < numbers.length; i++) {
            boolean alreadyCounted = false;

            for(int j = 0; j < i; j++) {
                if(numbers[i] == numbers[j]) {
                    alreadyCounted = true;
                    break;
                }
            }

            if(alreadyCounted) {
                continue;
            }

            int count = 0;
            for(int j = 0; j < numbers.length; j++) {
                if(numbers[j] == numbers[i]) {
                    count++;
                }
            }

            System.out.println(numbers[i] + " appears " + count + " times");

            if(count > mostFrequency) {
                mostFrequency = count;
                mostFrequentNumber = numbers[i];
            }

            if(count < leastFrequency) {
                leastFrequency = count;
                leastFrequentNumber = numbers[i];
            }
        }



        System.out.println();
        System.out.println("Most Frequent Number : " + mostFrequentNumber);
        System.out.println("Frequency : " + mostFrequency);

        System.out.println();

        System.out.println("Least Frequent Number : " + leastFrequentNumber);
        System.out.println("Frequency : " + leastFrequency);
    }
}
