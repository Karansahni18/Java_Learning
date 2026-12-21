public class Main {

    public static void main(String[] args) {

        // String storage
        StorageImpl<String> stringStorage = new StorageImpl<>();

        stringStorage.store("Hello");

        String stringValue = stringStorage.retrieve();

        System.out.println("String: " + stringValue);


        // Integer storage
        StorageImpl<Integer> integerStorage = new StorageImpl<>();

        integerStorage.store(100);

        Integer integerValue = integerStorage.retrieve();

        System.out.println("Integer: " + integerValue);


        // Dog storage
        StorageImpl<Dog> dogStorage = new StorageImpl<>();

        Dog dog = new Dog("Bruno");

        dogStorage.store(dog);

        Dog dogValue = dogStorage.retrieve();

        System.out.println("Dog: " + dogValue);


        // Interface reference
        Storage<String> storage = new StorageImpl<>();

        storage.store("Java Generics");

        String value = storage.retrieve();

        System.out.println("Interface reference: " + value);


        // Invalid operation — should NOT compile
        // integerStorage.store("Hello");
    }
}