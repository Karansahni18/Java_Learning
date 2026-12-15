public class Main {

    public static void main(String[] args) {

        int[][] matrix = {
                {10,20,30},
                {40,50,60},
                {70,80,90}
        };

        printMatrixRowWise(matrix);
        System.out.println();
        printMatrixColWise(matrix);
        System.out.println();
        printRowLastToFirst(matrix);
        System.out.println();
        printRowInReverse(matrix);
        System.out.println();
        printElementPositions(matrix);
        System.out.println();
        printFirstColumn(matrix);
        System.out.println();
        printLastColumn(matrix);
        System.out.println();
        printFirstRow(matrix);
        System.out.println();
        printLastRow(matrix);
        System.out.println();

    }

    public static void printMatrixRowWise(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void printMatrixColWise(int[][] matrix) {
        for (int col = 0; col < matrix.length; col++) {
            for (int row = 0; row < matrix.length; row++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void printRowLastToFirst(int[][] matrix) {
        for (int row = matrix.length - 1; row >= 0; row--) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void printRowInReverse(int[][] matrix) {
        for (int row = 0; row  < matrix.length; row++) {
            for (int col = matrix[row].length -1; col >= 0; col--) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void printElementPositions(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.printf("matrix[%d][%d] = %d%n" , row, col, matrix[row][col]);
            }
            System.out.println();
        }
    }

    public static void printFirstColumn(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < 1; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void printLastColumn(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = matrix[row].length - 1; col > matrix[row].length - 1-1; col--) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void printFirstRow(int[][] matrix) {
        for (int row = 0; row < 1; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void printLastRow(int[][] matrix) {
        for (int row = matrix.length - 1; row > matrix.length - 1 - 1; row--) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }
}
