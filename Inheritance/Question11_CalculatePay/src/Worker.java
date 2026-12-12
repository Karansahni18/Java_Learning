public class Worker {

    private String name;
    private String birthDate;

    public Worker(String name, String birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public void displayInfo() {

        System.out.println("=========== " + getClass().getSimpleName() + " ===========");
        System.out.println("Name           : " + name);
        System.out.println("Birth Date     : " + birthDate);
    }
}
