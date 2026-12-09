public class MovieTicket {

    private String movieName;
    private String seatNumber;
    private double price;
    private boolean booked;

    public String getMovieName() {
        return movieName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setMovieName(String movieName) {
        if(movieName == null || movieName.isBlank()){
            System.out.println("Invalid movie name");
            return;
        }
        this.movieName = movieName;
    }

    public void setSeatNumber(String seatNumber) {
        if(seatNumber == null || seatNumber.isBlank()){
            System.out.println("Invalid seat number");
            return;
        }
        this.seatNumber = seatNumber;
    }

    public void setPrice(double price) {
        if(price < 0) {
            System.out.println("Invalid ticket price");
            return;
        }
        this.price = price;
    }

    public void bookTicket(){
        if (booked) {
            System.out.println("Ticket is already booked.");
            return;
        }

        booked = true;
        System.out.println("Ticket booked successfully.");
    }

    public void cancelTicket () {
        if(!booked){
            System.out.println("Ticket is not booked");
        } else {
            System.out.println("Ticket cancelled successfully");
            booked = false;
        }
    }

    public void displayTicket(){
        System.out.println("========== Movie Ticket ==========");
        System.out.println("Movie  : " + movieName);
        System.out.println("Seat   : " + seatNumber);
        System.out.printf("Price  : ₹%.2f%n", price);
        System.out.println("Booked : " + booked);
        System.out.println("==================================");
    }
}
