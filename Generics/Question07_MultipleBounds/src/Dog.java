public class Dog extends Animal implements Printable{
    @Override
    public void print() {

        System.out.println(getClass().getSimpleName());
    }
}
