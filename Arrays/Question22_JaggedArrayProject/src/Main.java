public class Main {

    public static void main(String[] args) {

        int[][] cinema = {
                {1,0,1},
                {0,0,1,1,1},
                {1,1},
                {0,1,0,1}
        };

        printCinemaLayout(cinema);
        System.out.println();
        printReservedSeats(cinema);
        System.out.println();
        printEmptySeats(cinema);
        System.out.println();
        printTotalReservedSeats(cinema);
        System.out.println();
        printTotalEmptySeats(cinema);
        System.out.println();
        printRowMostReserved(cinema);
        System.out.println();
        printRowMostEmpty(cinema);
        System.out.println();
        printOccupancyPercentage(cinema);
        System.out.println();
        searchEmptySeats(cinema);
        System.out.println();
        printEmptyRows(cinema);
        System.out.println();
        printLongestRow(cinema);
        System.out.println();
        printShortestRow(cinema);
        System.out.println();
        printOccupancyEveryRow(cinema);
        System.out.println();
        printTwoConsecutiveSeats(cinema);

    }

    public static void printCinemaLayout(int[][] array) {

        for(int i = 0; i < array.length; i++) {
            System.out.print("Row " + (i + 1) + " : ");
            for(int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printReservedSeats(int[][] array) {

        for(int i = 0; i < array.length; i++) {
            int count = 0;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 1) {
                    count++;
                }
            }
            System.out.printf("Row %d Reserved : %d%n" , i + 1 , count);
        }
    }

    public static void printEmptySeats(int[][] array) {

        for(int i = 0; i < array.length; i++) {
            int count = 0;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 0) {
                    count++;
                }
            }
            System.out.printf("Row %d Empty Seats : %d%n" , i + 1 , count);
        }
    }

    public static void printTotalReservedSeats(int[][] array) {

        int count = 0;
        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 1) {
                    count++;
                }
            }
        }
        System.out.printf("Total Reserved Seats : %d%n" , count);
    }

    public static void printTotalEmptySeats(int[][] array) {

        int count = 0;
        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 0) {
                    count++;
                }
            }
        }
        System.out.printf("Total Empty Seats : %d%n" , count);
    }

    public static void printRowMostReserved(int[][] array) {

        int mostReserved = 0;
        int rowNumber = 0;
        for(int i = 0; i < array.length; i++) {
            int count = 0;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 1) {
                    count++;
                }
            }
            if(count > mostReserved) {
                mostReserved = count;
                rowNumber = i;
            }
        }
        System.out.printf("Best Occupied Row : %d%n" , rowNumber + 1);
        System.out.printf("Reserved Seats : %d%n" , mostReserved);
    }

    public static void printRowMostEmpty(int[][] array) {

        int mostEmpty = 0;
        int rowNumber = 0;
        for(int i = 0; i < array.length; i++) {
            int count = 0;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 0) {
                    count++;
                }
            }
            if(count > mostEmpty) {
                mostEmpty = count;
                rowNumber = i;
            }
        }
        System.out.printf("Best Non-Occupied Row : %d%n" , rowNumber + 1);
        System.out.printf("Empty Seats : %d%n" , mostEmpty);
    }

    public static void printOccupancyPercentage(int[][] array) {

        int countReserved = 0;
        int countTotal = 0;
        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 1) {
                    countReserved++;
                }
                 countTotal++;
            }
        }
        double occupancyPercentage = (countReserved * 100.0) / countTotal;
        System.out.printf("Occupancy : %.2f%n" , occupancyPercentage);
    }

    public static void searchEmptySeats(int[][] array) {
        for(int i = 0; i < array.length; i++) {
            int count = 0;
            boolean flag = false;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 0) {
                    count++;
                    flag = true;
                }
            }
            if(flag) {
                System.out.printf("Empty Seat Found%n");
                System.out.printf("Row : %d%n" , i + 1);
                System.out.printf("Seats : %d%n" , count);
            } else {
                System.out.printf("Row %d is Full%n" , i + 1);
            }
        }
    }

    public static void printEmptyRows(int[][] array) {
        for(int i = 0; i < array.length; i++) {
            int count = 0;
            boolean flag = false;

            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 0) {
                    count++;
                    flag = true;
                }
            }
            if(count == array[i].length) {
                System.out.printf("Row %d is Completely Empty%n", i + 1);
            } else if(flag) {
                System.out.printf("Row %d is partially Empty%n", i + 1);
            } else {
                System.out.printf("Row %d is Full%n", i + 1);
            }
        }
    }

    public static void printLongestRow(int[][] array) {
        int longestRow = array[0].length;
        int seatCounter = 0;
        int reservedSeatCounter = 0;
        int emptySeatCounter = 0;
        int rowNumber = 0;
        for(int i = 0; i < array.length; i++) {
            int seatCount = 0;
            int reservedSeatCount = 0;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 1) {
                    reservedSeatCount++;
                }
                seatCount++;
            }
            if(array[i].length > longestRow) {
                longestRow = array[i].length;
                seatCounter = seatCount;
                reservedSeatCounter = reservedSeatCount;
                emptySeatCounter = seatCount - reservedSeatCount;
                rowNumber = i;
            }
        }

        System.out.printf("Longest Row : %d%n" , rowNumber + 1);
        System.out.printf("Number of seats : %d%n" , seatCounter);
        System.out.printf("Reserved seats : %d%n" , reservedSeatCounter);
        System.out.printf("Empty seats : %d%n" , emptySeatCounter);

    }

    public static void printShortestRow(int[][] array) {

        int shortestRow = array[0].length;
        int seatCounter = 0;
        int reservedSeatCounter = 0;
        int emptySeatCounter = 0;
        int rowNumber = 0;
        for(int i = 0; i < array.length; i++) {
            int seatCount = 0;
            int reservedSeatCount = 0;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 1) {
                    reservedSeatCount++;
                }
                seatCount++;
            }
            if(array[i].length < shortestRow) {
                shortestRow = array[i].length;
                seatCounter = seatCount;
                reservedSeatCounter = reservedSeatCount;
                emptySeatCounter = seatCount - reservedSeatCount;
                rowNumber = i;
            }
        }

        System.out.printf("Shortest Row : %d%n" , rowNumber + 1);
        System.out.printf("Number of seats : %d%n" , seatCounter);
        System.out.printf("Reserved seats : %d%n" , reservedSeatCounter);
        System.out.printf("Empty seats : %d%n" , emptySeatCounter);
    }

    public static void printOccupancyEveryRow(int[][] array) {


        for(int i = 0; i < array.length; i++) {
            int countReserved = 0;
            int countTotal = 0;
            for(int j = 0; j < array[i].length; j++) {
                if(array[i][j] == 1) {
                    countReserved++;
                }
                countTotal++;
            }
            double occupancyPercentage = (countReserved * 100.0) / countTotal;
            System.out.printf("Row %d : %.2f%n" ,i + 1 , occupancyPercentage);
        }

    }

    public static void printTwoConsecutiveSeats(int[][] array) {

        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length - 1; j++) {
                if(array[i][j] == 0 && array[i][j + 1] == 0) {
                    System.out.printf("Two consecutive empty seats found.%n");
                    System.out.printf("Row : %d%n" , i + 1);
                    break;
                }
            }
        }
    }
}
