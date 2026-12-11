public class Main {

    public static void main(String[] args) {

        String text = "   Java Programming Java   ";
        String csv = "Apple,Banana,Mango,Grapes";

        // TODO

        System.out.println(text.trim());
        System.out.println(text.strip());
        System.out.println(text.replaceFirst("Java" , "Python").trim());
        System.out.println(text.replace("Java" , "Python").strip());
        System.out.println(text.replaceAll("[a,e,i,o,u]" , "*").trim());
        String[] fruits = csv.split(",");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        System.out.println(String.join(" " , "Java" ,"is" , "awesome"));
        System.out.println("=".repeat(30));
        String s1 = "Hello";
        String s2 = "World";
        System.out.println(s1.concat(s2));

        System.out.println("987654".matches("\\d+"));

        String result = String.format(
                "Name : %s%nAge  : %d%nCGPA : %.2f",
                "Karan",
                22,
                8.75);

        System.out.println(result);

        String result1 = """
                Name : %s
                Age  : %d
                CGPA : %.2f
                """.formatted(
                "Karan",
                22,
                8.75);

        System.out.println(result1);

        String student = """
                ========== Student ==========
                Name : Karan
                Age  : 22
                CGPA : 8.75
                =============================
                """;

        System.out.println(student);
    }
}