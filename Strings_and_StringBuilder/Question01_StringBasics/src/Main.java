public class Main {

    public static void main(String[] args) {

        String text1 = "Java Programming";
        String text2 = "";
        String text3 = "      ";

        // TODO

        System.out.println("Length : " + text1.length());
        System.out.println("First Character : " + text1.charAt(3));
        System.out.println("Last Character : " + text1.charAt(text1.length() - 1));
        System.out.println("Programming : " + text1.substring(text1.indexOf("P")));
        System.out.println("Java : " + text1.substring(0, 4));
        System.out.println(text2.isEmpty());
        System.out.println(text3.isBlank());
        System.out.println(text3.isEmpty());
    }
}