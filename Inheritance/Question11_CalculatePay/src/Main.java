public class Main {

    public static void main(String[] args) {

        SalariedEmployee salaried =
                new SalariedEmployee(
                        "Karan",
                        "12/08/2003",
                        "10/01/2025",
                        85000);

        HourlyEmployee hourly =
                new HourlyEmployee(
                        "Rahul",
                        "20/05/2002",
                        "15/02/2025",
                        500,
                        160);

        salaried.displayInfo();
        System.out.printf("Monthly Pay    : %.2f%n", salaried.calculatePay());

        System.out.println();

        hourly.displayInfo();
        System.out.printf("Monthly Pay    : %.2f%n", hourly.calculatePay());
    }
}