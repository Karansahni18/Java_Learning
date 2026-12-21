public class AnimalProcessor<T extends Animal & Printable> {

    private T animal;

    public AnimalProcessor(T animal) {
        this.animal = animal;
    }

    public T getAnimal() {
        return animal;
    }

    public void process() {

        animal.eat();
        animal.print();
        System.out.println();
    }
}
