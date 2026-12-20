public class Main {

    public static void main(String[] args) {

        Person.Address address = new Person("Karan").new Address("Jaipur");

        address.display();

        address.changePersonName();

        address.display();


    }
}

class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    class Address {

        private String city;
        public Address(String city) {
            this.city = city;
        }

        void display() {

            System.out.printf("Name: %s%n" , name);
            System.out.printf("City: %s%n" , city);
        }

        void changePersonName() {

            name = "Rahul";
        }
    }
}
