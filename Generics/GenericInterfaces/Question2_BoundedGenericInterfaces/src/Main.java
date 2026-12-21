public class Main {

    public static void main(String[] args) {

        NumberProcessor<Integer> integerProcessor =
                new NumberProcessor<>();

        NumberProcessor<Double> doubleProcessor =
                new NumberProcessor<>();

        NumberProcessor<Long> longProcessor =
                new NumberProcessor<>();


        System.out.println("Integer: "
                + integerProcessor.process(100));

        System.out.println("Double: "
                + doubleProcessor.process(99.99));

        System.out.println("Long: "
                + longProcessor.process(500L));


        // Using the interface as the reference type

        Processor<Integer> processor =
                new NumberProcessor<>();

        System.out.println("Interface reference: "
                + processor.process(250));


        // Invalid - String does not satisfy T extends Number

//         NumberProcessor<String> stringProcessor =
//                 new NumberProcessor<>();
    }
}