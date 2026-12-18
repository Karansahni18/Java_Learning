public class Main {

    public static void main(String[] args) {

        Address address = new Address("Jaipur");

        Employee e1 = new Employee("Karan", address);
        Employee e2 = new Employee(e1);

        e2.getAddress().setCity("Delhi");

        System.out.println(e1.getAddress().getCity());
        System.out.println(e2.getAddress().getCity());
    }
}
class Address {
    private String city;

    public Address(String city) {
        this.city = city;
    }

    public Address(Address other) {
        this.city = other.city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }
}
class Employee {

    private String name;
    private Address address;

    public Employee(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Copy constructor
    public Employee(Employee other) {
        this.name = other.name;
        this.address = new Address(other.address);
    }

    public Address getAddress() {
        return address;
    }
}