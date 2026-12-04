import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your character :");
        char n = scanner.next().charAt(0);

        if(Character.isLetter(n)) {
            switch (n) {
                case 'A', 'E', 'I', 'O', 'U', 'a', 'e', 'i', 'o', 'u' ->
                        System.out.printf("Character %c is a vowel%n", n);
                default -> System.out.printf("Character %c is a consonant%n", n);
            }
        } else {
            System.out.printf("Character %c is not a Valid Letter%n", n);
        }


            scanner.close();
    }
}
