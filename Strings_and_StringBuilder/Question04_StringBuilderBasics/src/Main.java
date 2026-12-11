public class Main {

    public static void main(String[] args) {

        StringBuilder builder = new StringBuilder("Java");

        // TODO
        builder.append(" Programming");
        System.out.println(builder);
//        System.out.println(builder.append(" Programming"));
        int n = builder.length();
        System.out.println(n);
        System.out.println(builder.capacity());
        builder.append(" is Awesome");
        System.out.println(builder);
        StringBuilder builder2 = new StringBuilder();
        builder2.append("Hello").append("World");
        System.out.println(builder2);
        StringBuilder builder3 =
                new StringBuilder(100);
        System.out.println(builder3.capacity());
        System.out.println(builder3);

    }
}