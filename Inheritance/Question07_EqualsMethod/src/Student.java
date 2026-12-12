public class Student {

    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null) {
            return false;
        }

        Student other;
        if (obj instanceof Student) {
            other = (Student) obj;
        } else {
            return false;
        }

        return name.equals(other.name) && age == other.age;
    }
}
