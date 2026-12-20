public class Main {

    public static void main(String[] args) {

        Person person = new Person("Karan");

        Person.Profile profile = person.new Profile("Student Profile");

        profile.displayNames();
    }
}

class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    class Profile {
        private String name;

        public Profile(String name) {
            this.name = name;
        }

        void displayNames() {

            System.out.printf("Profile name: %s%n", this.name );
            System.out.printf("Person name: %s%n", Person.this.name);
        }
    }
}
