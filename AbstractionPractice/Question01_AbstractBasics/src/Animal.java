public abstract class Animal {

    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(getName()+ " is eating");
    }

    public void sleep() {
        System.out.println(getName() + " is sleeping");
    }

    public abstract void makeSound();

    public String getName() {
        return name;
    }
}
