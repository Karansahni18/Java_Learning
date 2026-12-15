public class Main {

    public static void main(String[] args) {

        int[][] matrix = {
                {10,20,30},
                {40,50,60},
                {70,80,90}
        };
        printMainDiagonal(matrix);
        printMainDiagonalSum(matrix);
        printSecondaryDiagonal(matrix);
        printSecondaryDiagonalSum(matrix);
        printMainDiagonalValues(matrix);
        printDiagonalElements(matrix);
        printDiagonals(matrix);
    }

    public static void printMainDiagonal(int[][] matrix) {
        for(int row = 0; row < matrix.length; row++){
            for(int col = row; col <= row; col++){
                System.out.print(matrix[row][col]);
            }
            System.out.println();
        }
    }

    public static void printMainDiagonalSum(int[][] matrix) {
        int sum = 0;
        for(int row = 0; row < matrix.length; row++){
            for(int col = row; col <= row; col++){
                sum += matrix[row][col];
            }
        }
        System.out.printf("Main Diagonal Sum : %d%n" , sum);
    }

    public static void printSecondaryDiagonal(int[][] matrix) {
        for(int row = 0; row < matrix.length; row++){
            for(int col = matrix[row].length - row - 1; col >= matrix[row].length - row - 1; col--){
                System.out.print(matrix[row][col]);
            }
            System.out.println();
        }
    }

    public static void printSecondaryDiagonalSum(int[][] matrix) {
        int sum = 0;
        for(int row = 0; row < matrix.length; row++){
            for(int col = matrix[row].length - row - 1; col >= matrix[row].length - row - 1; col--){
                sum += matrix[row][col];
            }
//            System.out.println();
        }
        System.out.printf("Main Secondar Diagonal Sum : %d%n" , sum);
    }

    public static void printMainDiagonalValues(int[][] matrix) {
        int highestValue = Integer.MIN_VALUE;
        int lowestValue = Integer.MAX_VALUE;
        for(int row = 0; row < matrix.length; row++){
            for(int col = row; col <= row; col++){
//                System.out.print(matrix[row][col]);
                if(matrix[row][col] > highestValue){
                    highestValue = matrix[row][col];
                }
                if(matrix[row][col] < lowestValue){
                    lowestValue = matrix[row][col];
                }
            }
//            System.out.println();
        }
        System.out.printf("Smallest Value Main Diagonal : %d%n" , lowestValue);
        System.out.printf("Largest Value Main Diagonal  : %d%n" , highestValue);
    }

    public static void printDiagonalElements(int[][] matrix) {
        int counter = 0;
        for(int row = 0; row < matrix.length; row++){
            for(int col = row; col <= row; col++){
//                System.out.print(matrix[row][col]);
                if(matrix[row][col] > 40){
                    counter++;
                }
            }
            System.out.println();
        }
        System.out.format("Number of elements which are greater than 40 = %d%n", counter);
    }

    public static void printDiagonals(int[][] matrix) {
        System.out.print("Main : ");
        for(int row = 0; row < matrix.length; row++){
            for(int col = row; col <= row; col++){
                System.out.print(matrix[row][col] + " ");
            }
//            System.out.println();
        }

        System.out.println();
        System.out.print("Secondary : ");
        for(int row = 0; row < matrix.length; row++){
            for(int col = matrix[row].length - row - 1; col >= matrix[row].length - row - 1; col--){
                System.out.print(matrix[row][col] + " ");
            }
//            System.out.println();
        }
        System.out.println();
    }
}
