public class Main {

    public static void main(String[] args) {

        Outer outer = new Outer();

        Outer.Nested nested = new Outer.Nested();

        nested.print(outer);
    }
}

class Outer {

    private final int x = 10;

    static class Nested {

        void print(Outer outer) {
            System.out.println(outer.x);
        }
    }
}
