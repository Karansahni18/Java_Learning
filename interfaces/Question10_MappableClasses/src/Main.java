import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Mappable building = new Building(
                "Google Office",
                "Commercial",
                "Jaipur"
        );

        Mappable utilityLine = new UtilityLine(
                "Power Line",
                "Electricity",
                "Jaipur"
        );

        Mappable park = new Park(
                "Central Park",
                "Jaipur",
                25.5
        );

//        System.out.println(building.getLabel());
//        System.out.println(building.map());
//
//        System.out.println(utilityLine.getLabel());
//        System.out.println(utilityLine.map());

        List<Mappable> mappables = new ArrayList<>();

        mappables.add(building);
        mappables.add(utilityLine);
        mappables.add(park);

        for (Mappable mappable : mappables) {
            System.out.println(mappable.getLabel());
            System.out.println(mappable.map());
        }
    }
}
