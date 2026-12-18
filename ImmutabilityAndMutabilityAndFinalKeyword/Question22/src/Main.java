public class Main {

    public static void main(String[] args) {

    }
}
class Address {

    private String city;

    public Address(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

final class Employee {

    private final int id;
    private final String name;
    private final Address address;

    public Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address == null ? null : new Address(address.getCity());
    }

    public Address getAddress() {
        return address == null ? null : new Address(address.getCity());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}