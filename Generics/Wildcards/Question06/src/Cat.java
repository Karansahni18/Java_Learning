public class Cat extends Animal{

    public Cat(String name) {
        super(name);
    }

    public void meow(){
        System.out.println(getClass().getSimpleName() + " is meowing");
    }

    @Override
    public String toString() {
        return "Cat{name='" + getName() + "'}";
    }
}