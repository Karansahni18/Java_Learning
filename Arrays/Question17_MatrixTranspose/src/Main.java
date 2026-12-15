public class Main {

    public static void main(String[] args) {

        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        printMatrix(matrix);
        printTranspose(matrix);
        printTransposeSumRow(matrix);
        printTransposeSumColumn(matrix);
        printMatrix(matrix);
        System.out.println();
        printReverseTranspose(matrix);
    }
    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printTranspose(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }
    }

    public static void printTransposeSumRow(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            int sum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
//                System.out.print(matrix[j][i] + " ");
                sum += matrix[j][i];
            }
            System.out.printf("Row %d Sum : %d%n" , i + 1 , sum);
        }
    }

    public static void printTransposeSumColumn(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            int sumColumn = 0;
            for (int j = 0; j < matrix[i].length; j++) {
//                System.out.print(matrix[j][i] + " ");
                sumColumn += matrix[i][j];
            }
            System.out.printf("Column %d Sum : %d%n" , i + 1 , sumColumn);
        }
    }

    public static void printReverseTranspose(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = matrix.length - 1; j >= 0; j--) {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }
    }
}
