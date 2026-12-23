import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> names = List.of("Aman", "Riya", "Kabir", "Meera");

        List<String> result = names.parallelStream()
                .filter(name -> name.length() >= 4)
                .map(String::toUpperCase)
                .toList();



        System.out.println(result);
    }
}
