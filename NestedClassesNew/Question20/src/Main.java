public class Main {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        calculator.calculate();
    }

}

class Calculator {

    void calculate() {

        class Operation {

            void add() {
                System.out.println("Sum: " + (10 + 20));
            }
        }

        Operation operation = new Operation();
        operation.add();
    }
}