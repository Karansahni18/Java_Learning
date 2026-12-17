public class Main {

    public static void main(String[] args) {

        Calculator addition = (a , b) -> a + b;
        Calculator subtraction = (a , b) -> a - b;
        Calculator multiplication = (a , b) -> a * b;
        Calculator division = (a , b) -> a / b;

        System.out.println(addition.calculate(10, 20));
        System.out.println(subtraction.calculate(10, 20));
        System.out.println(multiplication.calculate(10, 20));
        System.out.println(division.calculate(10, 20));

        Calculator maximum = (a , b) -> {
            if(a > b) {
                return a;
            }

            return b;
        };

        Calculator remainder = (a , b) -> a % b;
        System.out.println(maximum.calculate(10, 20));
        System.out.println(remainder.calculate(103, 20));

        calculateAndPrint(addition, 10, 5);
        calculateAndPrint(multiplication, 10, 5);
        calculateAndPrint(remainder, 10, 3);

        Calculator power = (a , b) -> (int) Math.pow(a,b);

        StringProcessor uppercase =
                value -> value.toUpperCase();
        StringProcessor lowercase = value -> value.toLowerCase();
        StringProcessor reverse =
                value -> new StringBuilder(value).reverse().toString();

        processAndPrint(uppercase, "hello world");
        processAndPrint(lowercase, "HELLO WORLD");
        processAndPrint(reverse, "Java");
    }

    public static void calculateAndPrint(Calculator calculator ,
                      int a  , int b) {
        int result = calculator.calculate(a , b);
        System.out.println(result);
    }

    public static void processAndPrint(
            StringProcessor processor,
            String value) {

        String result = processor.process(value);
        System.out.println(result);
    }
}
