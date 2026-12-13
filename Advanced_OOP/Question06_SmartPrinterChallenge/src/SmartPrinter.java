public class SmartPrinter {

    private int tonerLevel;
    private int totalPagesPrinted;
    private boolean duplex;

    public SmartPrinter(int tonerLevel, boolean duplex) {
        this.tonerLevel = tonerLevel < 0 || tonerLevel > 100 ? 100 : tonerLevel;
        this.duplex = duplex;
    }

    public void addToner(int amount) {

        if(amount <= 0) {
            System.out.println("Invalid toner amount.");
            return;
        } else {
            tonerLevel += amount;
            if(tonerLevel > 100) {
                this.tonerLevel = 100;
                System.out.println("Toner filled to maximum.");
            } else {
                System.out.println("Added " + amount + "% toner.");
            }
        }
    }

    public void printPages(int pages) {
        if (pages <= 0) {
            System.out.println("Invalid pages amount.");
            return;
        }

        // Validate first
        if (pages > tonerLevel) {
            System.out.println("Not enough toner.");
            return;
        }

        int actualSheets;
        if (duplex) {
            actualSheets = (pages / 2) + (pages % 2);
        } else {
            actualSheets = pages;
        }

        tonerLevel -= pages;
        totalPagesPrinted += pages;

        System.out.println("Printed " + pages + " pages.");
        System.out.println("Sheets used : " + actualSheets);
    }

    public void displayStatus() {
        System.out.println("========== " + getClass().getSimpleName() + " ==========");
        System.out.println("Toner Level         : " +  tonerLevel);
        System.out.println("Total Pages Printed : " +  totalPagesPrinted);
        System.out.println("Duplex Printing     : " + duplex);
        System.out.println("=============================");
    }
}
