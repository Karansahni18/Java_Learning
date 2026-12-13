public class Main {

    public static void main(String[] args) {

        SmartPrinter printer =
                new SmartPrinter(50, true);

        printer.displayStatus();

        System.out.println();

        printer.addToner(30);

        printer.printPages(15);

        printer.printPages(60);

        printer.addToner(40);

        printer.printPages(20);

        System.out.println();

        printer.displayStatus();
    }
}