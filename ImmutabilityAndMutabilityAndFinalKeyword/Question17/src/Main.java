public class Main {

    public static void main(String[] args) {

        Parent p = new Child();
        Child c = new Child();

        p.finalMethod();
        ((Child) p).privateMethod();
        p.staticMethod();
        p.normalMethod();

        System.out.println("----");

        c.staticMethod();
        c.normalMethod();
    }
}
class Parent {

    final void finalMethod() {
        System.out.println("Parent final");
    }

    private void privateMethod() {
        System.out.println("Parent private");
    }

    static void staticMethod() {
        System.out.println("Parent static");
    }

    void normalMethod() {
        System.out.println("Parent normal");
    }
}

class Child extends Parent {

    // A
    // void finalMethod() {
    //     System.out.println("Child final");
    // }

    // B
    void privateMethod() {
        System.out.println("Child private");
    }

    // C
    static void staticMethod() {
        System.out.println("Child static");
    }

    // D
    @Override
    void normalMethod() {
        System.out.println("Child normal");
    }
}