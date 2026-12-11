public class Main {

    public static void main(String[] args) {

        String text = "Java Programming";
        String language1 = "Java";
        String language2 = "java";
        String language3 = "Python";

        // TODO
        System.out.println("Contains Program : " + text.contains("Program"));
        System.out.println("Starts With java : " + text.startsWith("Java"));
        System.out.println("Ends With ing    : " + text.endsWith("ing"));
        System.out.println("First index of a : " + text.indexOf("a"));
        System.out.println("Last index of a  : " + text.lastIndexOf("a"));
        System.out.println("Equals           : " + language1.equals(language2));
        System.out.println("equalsIgnoreCase : " + language1.equalsIgnoreCase(language2));
        System.out.println("Compare to       : " + language1.compareTo(language3));
    }
}