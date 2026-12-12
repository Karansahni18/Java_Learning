public class Main {

    public static void main(String[] args) {

        Person person = new Person("Karan", 22);

        System.out.println(person);

        System.out.println();

        System.out.println(person.getClass());

        System.out.println(person.getClass().getSimpleName());

        System.out.println();

        System.out.println(person.toString());
    }
}