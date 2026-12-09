public class Main {

    public static void main(String[] args) {

        MovieTicket ticket = new MovieTicket();

        ticket.setMovieName("Interstellar");
        ticket.setSeatNumber("A15");
        ticket.setPrice(350);

        ticket.displayTicket();

        System.out.println();

        ticket.bookTicket();

        System.out.println();

        ticket.bookTicket();

        System.out.println();

        ticket.cancelTicket();

        System.out.println();

        ticket.cancelTicket();

        System.out.println();

        ticket.setPrice(-100);

        ticket.setSeatNumber("");

        ticket.displayTicket();
    }
}
