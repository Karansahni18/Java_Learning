public class Cow extends Animal {

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println(getClass().getSimpleName() + " moos.");
    }
}
