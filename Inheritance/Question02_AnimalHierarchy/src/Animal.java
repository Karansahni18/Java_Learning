public class Animal {

    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void eat() {
        System.out.println(getClass().getSimpleName() + " is eating");
    }

    public void sleep() {
        System.out.println(getClass().getSimpleName() + " is sleeping");
    }

    public void displayInfo() {

        System.out.println();
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }

}
