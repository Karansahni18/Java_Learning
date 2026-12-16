import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<>(List.of("Delhi","Mumbai",
                "Jaipur" , "Pune" , "Chennai"));
        cities.remove("Mumbai");
        System.out.println(cities);
        cities.remove(cities.getLast());
        System.out.println(cities);

        ArrayList<Integer> numbers = new ArrayList<>(List.of(1,2,3,4,5));
        numbers.clear();
        System.out.println(numbers.isEmpty());

        ArrayList<String> teamA = new ArrayList<>(List.of("Aman","Priya","Rahul"));
        ArrayList<String> teamB = new ArrayList<>();
        teamB.add("Sneha");
        teamB.add("Rohan");
        teamB.add("Karan");
        teamB.add("Aman");
        teamA.addAll(teamB);
        System.out.println(teamA);
        ArrayList<String> list1 = new ArrayList<>(List.of("Java","Python","C","JavaScript"));
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Python");
        list2.add("JavaScript");
        list1.removeAll(list2);
        System.out.println(list1);
        ArrayList<String> list3 = new ArrayList<>(List.of("Java","Python","C","JavaScript"));
        ArrayList<String> list4 = new ArrayList<>();
        list4.add("Python");
        list4.add("JavaScript");
        list3.retainAll(list4);
        System.out.println(list3);
        ArrayList<String> fruits = new ArrayList<>(List.of("Apple","Pear","Raspberry"));
        fruits.add("Orange");
        String[] array = fruits.toArray(new String[4]);
        for(int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }
        fruits.add("Watermelon");
        System.out.println(Arrays.toString(fruits.toArray()));
        System.out.println(Arrays.toString(array));
    }
}
