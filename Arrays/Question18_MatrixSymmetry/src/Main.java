public class Main {

    public static void main(String[] args) {

        int[][] matrix1 = {
                {1,2,3},
                {2,4,5},
                {3,5,6}
        };

        int[][] matrix2 = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        printMatrix(matrix1);
        System.out.println();
        printMatrix(matrix2);
        System.out.println();
        isSymmetric2(matrix1);
        System.out.println();
        isSymmetric2(matrix2);
        System.out.println();
        printMatchingPairs(matrix1);
        System.out.println();
        printMatchingPairs(matrix2);
        System.out.println();
        printCountMirroredPairs(matrix1);
        System.out.println();
        printCountMirroredPairs(matrix2);
        System.out.println();
        isSymmetricPositionFail(matrix1);
        System.out.println();
        isSymmetricPositionFail(matrix2);


    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean isSymmetric(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                if (matrix[i][j] != matrix[j][i]) {
//                    System.out.println("Not symmetric");
                    return false;
                }
            }
        }

        return true;
    }

    public static void isSymmetric2(int[][] matrix) {
        if(isSymmetric(matrix)) {
            System.out.println("Matrix is Symmetric");
        } else {
            System.out.println("Matrix is not symmetric");
        }
    }

    public static void printMatchingPairs(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] == matrix[j][i]) {
                    System.out.printf(
                            "matrix[%d][%d] == matrix[%d][%d]%n",
                            i, j, j, i
                    );
                }
            }
        }
    }

    public static void printCountMirroredPairs(int[][] matrix) {
        int countEqual = 0;
        int countUnequal = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] == matrix[j][i]) {
//                    System.out.println(matrix[i][j]);
                    countEqual++;
                } else countUnequal++;
            }
        }
        System.out.printf("Number of Mirrored Pairs which are equal : %d\n", countEqual);
        System.out.printf("Number of Mirrored Pairs which are Unequal : %d\n", countUnequal);
    }

    public static void isSymmetricPositionFail(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] != matrix[j][i]) {
//                    System.out.println("Not symmetric");
                    System.out.printf("matrix[%d][%d] = %d%n", i, j ,matrix[i][j]);
                    System.out.printf("matrix[%d][%d] = %d%n", j, i,matrix[j][i]);
                    return;
                }
            }
        }

        System.out.format("It is symmetric matrix");
    }
}
