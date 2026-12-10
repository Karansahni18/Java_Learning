public class Main {

    public static void main(String[] args) {

        Person person1 = new Person("Karan");

        Person person2 = person1;

        System.out.println("Before Change");
        person1.display();
        person2.display();

        System.out.println();

        person2.setName("Rahul");

        System.out.println("After Changing person2");

        person1.display();
        person2.display();
    }
}