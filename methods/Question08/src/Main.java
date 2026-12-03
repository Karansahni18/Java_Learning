import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your alphabet :");
        char alphabet = scanner.next().charAt(0);

        if(!Character.isLetter(alphabet)){
            System.out.println("Invalid alphabet");
        } else {
            if(isVowel(alphabet)) {
                System.out.printf("Alphabet %c is a Vowel.%n" , alphabet);
            } else {
                System.out.printf("Alphabet %c is a Consonant.%n", alphabet);
            }
        }

        scanner.close();
    }

    public static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);

        return switch (ch) {
            case 'a' , 'e' , 'i' , 'o' , 'u' -> true;
            default -> false;
        };

    }
}
