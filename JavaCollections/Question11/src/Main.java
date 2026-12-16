import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<User> users = new HashSet<>();

        User u1 = new User(101, "Karan");

        System.out.println(users.add(u1));

        System.out.println(users.contains(u1));

        u1.setId(999);

//        System.out.println(users.add(u1));
        System.out.println(users.contains(u1));
        System.out.println(users.remove(u1));
        System.out.println(users.size());
    }
}
class User {
    private int id;
    private String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return id == user.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " " + name;
    }
}