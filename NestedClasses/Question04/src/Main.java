public class Main {

    public static void main(String[] args) {

        Person person = new Person("Karan");

        Person.Profile profile = person.new Profile();

        profile.printName();

        Person person1 = new Person("Karan");
        Person person2 = new Person("Rahul");

        Person.Profile profile1 = person1.new Profile();
        Person.Profile profile2 = person2.new Profile();

        profile1.printName(); // Karan
        profile2.printName(); // Rahul
    }
}

class Person {

    private String name;

    Person(String name) {
        this.name = name;
    }

    class Profile {

        void printName() {
            System.out.println("Name: " + name);
        }
    }
}
