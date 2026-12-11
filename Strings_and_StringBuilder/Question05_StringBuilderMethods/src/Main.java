public class Main {

    public static void main(String[] args) {

        StringBuilder builder =
                new StringBuilder("Java Programming");

        // TODO
        builder.insert(5, "Awesome ");
        System.out.println(builder);
        builder.delete(builder.indexOf("Awesome "), builder.indexOf("P"));
        System.out.println(builder);
        builder.deleteCharAt(builder.indexOf(" "));
        System.out.println(builder);
        builder.setCharAt(builder.indexOf("J"), 'j');
        System.out.println(builder);
        builder.reverse();
        System.out.println(builder);
        builder.reverse();
        System.out.println(builder);
        System.out.println("First Character: " + builder.charAt(0));
        System.out.println("Substring : " + builder.substring(builder.indexOf("P")));
    }
}