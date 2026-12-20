public class Main {

    public static void main(String[] args){


        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();

        inner.display();
    }
}

class Outer {

    private int instanceValue = 10;
    private static int staticValue = 20;

    class Inner {

        void display(){
            System.out.printf("Instance Value: %d%n", instanceValue);
            System.out.printf("Static Value: %d%n", staticValue);

        }

    }
}

