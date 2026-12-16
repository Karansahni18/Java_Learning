public class Main {

    public static void main(String[] args) {

        // Question 1 - CoffeeSize
        System.out.println("===== Coffee Sizes =====");
        for (CoffeeSize size : CoffeeSize.values()) {
            System.out.printf("%s -> ₹%d%n",
                    size, size.getPrice());
        }

        System.out.println();

        // Question 2 - PizzaSize
        System.out.println("===== Pizza Sizes =====");
        for (PizzaSize size : PizzaSize.values()) {
            System.out.printf("%s -> %d slices%n",
                    size, size.getSize());
        }

        System.out.println();

        // Question 3 - UserRole
        System.out.println("===== User Roles =====");
        for (UserRole role : UserRole.values()) {
            System.out.printf("%s -> Permission %d%n",
                    role, role.getPermissionLevel());
        }

        System.out.println();

        // Question 4 - Planet
        System.out.println("===== Planets =====");
        for (Planet planet : Planet.values()) {
            System.out.printf("%s -> Gravity %.2f%n",
                    planet, planet.getGravity());
        }

        System.out.println();

        // Question 5 - TrafficLight
        System.out.println("===== Traffic Lights =====");
        for (TrafficLight light : TrafficLight.values()) {
            System.out.printf("%s -> %s%n",
                    light, light.getAction());
        }

        System.out.println();

        // Question 6 - PaymentStatus
        System.out.println("===== Payment Status =====");
        for (PaymentStatus status : PaymentStatus.values()) {
            System.out.printf("%s -> %s%n",
                    status, status.getMessage());
        }

        System.out.println();

        // Question 7 - Difficulty
        System.out.println("===== Difficulty =====");
        for (Difficulty difficulty : Difficulty.values()) {
            System.out.printf("%s -> %s%n",
                    difficulty, difficulty.getDifficulty());
        }

        System.out.println();

        // Question 8 - OrderStatus
        System.out.println("===== Order Status =====");
        for (OrderStatus status : OrderStatus.values()) {
            status.displayStatus();
        }
    }
}