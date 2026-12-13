public class Animal {

    public void makeSound() {
        System.out.println("Some " + getClass().getSimpleName().toLowerCase() + " makes a sound.");
    }
}

class Cow extends Animal {

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println(getClass().getSimpleName() + " moos.");
    }
}

class Cat extends Animal {

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println(getClass().getSimpleName() + " meows.");
    }
}

class Dog extends Animal {

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println(getClass().getSimpleName() + " barks.");
    }
}



