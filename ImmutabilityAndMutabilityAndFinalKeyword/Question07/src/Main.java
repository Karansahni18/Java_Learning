public class Main {

    public static void main(String[] args) {

        String a = "Java";
        String b = "Java";
        String c = new String("Java");
        String d = c.intern();

        String e = "Ja";
        String f = e + "va";

        final String g = "Ja";
        String h = g + "va";

        a.concat(" Developer");
        c = c.concat(" Developer");

        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(d));
        System.out.println(d == b);
        System.out.println(a == f);
        System.out.println(a == h);
        System.out.println(c.equals("Java Developer"));
        System.out.println(d);
    }
}