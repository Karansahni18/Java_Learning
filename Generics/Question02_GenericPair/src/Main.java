public class Main {

    public static void main(String[] args) {

        Pair<String, Integer> age =  new Pair<>("Age" , 23);
        Pair<String, String> name = new Pair<>("Name" , "Karan");
        Pair<Integer, Double> pair = new Pair<>(10, 99.9);

        System.out.println(age.getKey() + ": " + age.getValue());
        System.out.println(name.getKey() + ": " + name.getValue());
        System.out.println(pair.getKey() + ": " + pair.getValue());

        Pair<String,Integer> studentMarks = new Pair<>("Karan" , 95);
        printPair(studentMarks);
    }

    public static void printPair(Pair<String , Integer> pair) {

        System.out.println(pair.getKey() + ": " + pair.getValue());
    }
}
