public class Dog extends Animal{

    public Dog(String name) {
        super(name);
    }

    public void bark(){
        System.out.println(getClass().getSimpleName() + " is barking");
    }

    @Override
    public String toString() {
        return "Dog{name='" + getName() + "'}";
    }
}