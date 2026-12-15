public class Main {

    public static void main(String[] args) {

        int[][] matrix = {
                {5,8,3,7},
                {2,9,6,1},
                {4,7,8,5},
                {9,2,1,6}
        };

        search(matrix,8);
        countOccurrences(matrix,7);
        findAllOccurrences(matrix,8);
        printNeighbors(matrix, 1, 2);
        countNumbers(matrix);
        mostFrequent(matrix);
        localMaximum(matrix);
        firstDuplicate(matrix);
    }

    public static void search(int[][] matrix, int target) {

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                if(matrix[i][j] == target){
                   System.out.printf("Row : %d%nColumn : %d%n", i, j);
                   return;
                }
            }
        }

        System.out.println("Value Not Found");
    }

    public static void countOccurrences(int[][] matrix, int target) {

        int count = 0;
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                if(matrix[i][j] == target){
                    count++;
                }
            }
        }

        if(count > 0) {
            System.out.printf("Occurrences : %d%n" , count);
        } else {
            System.out.println("Not Value Found");
        }
    }

    public static void findAllOccurrences(int[][] matrix, int target) {

        boolean flag = false;

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                if(matrix[i][j] == target){
                    if(!flag){
                        System.out.printf("%d found at%n", target);
                        flag = true;
                    }
                    System.out.printf("(%d,%d)%n", i, j);
                }
            }
        }

        if(!flag) {
            System.out.println("Value Not Found");
        }
    }

    public static void printNeighbors(int[][] matrix, int row, int col) {

        System.out.format("Current : %d%n" , matrix[row][col]);
        if(row - 1 >= 0) {
            System.out.format("Top : %d%n" , matrix[row - 1][col]);
        } else {
            System.out.format("No top element found%n");
        }

        if(row + 1 <= matrix.length - 1) {
            System.out.format("Bottom : %d%n" , matrix[row + 1][col]);
        } else {
            System.out.format("No Bottom element found%n");
        }

        if(col - 1 >= 0) {
            System.out.format("Left : %d%n" , matrix[row][col - 1]);
        } else {
            System.out.format("No Left element found%n");
        }

        if(col + 1 <= matrix[row].length - 1) {
            System.out.format("Right : %d%n" , matrix[row][col + 1]);
        } else {
            System.out.format("No Right element found%n");
        }
    }

    public static void countNumbers(int[][] matrix) {
        int evenCount = 0;
        int oddCount = 0;
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                if(matrix[i][j] % 2 == 0){
                    evenCount++;
                } else {
                    oddCount++;
                }
            }
        }

        System.out.println("Number of Even : " + evenCount);
        System.out.println("Number of Odd  : " + oddCount);
    }

    public static void mostFrequent(int[][] matrix) {

        int mostFrequent = matrix[0][0];
        int highestCount = 0;

        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < matrix[row].length; col++) {

                int current = matrix[row][col];
                int count = 0;

                for (int i = 0; i < matrix.length; i++) {
                    for (int j = 0; j < matrix[i].length; j++) {

                        if (matrix[i][j] == current) {
                            count++;
                        }

                    }
                }

                if (count > highestCount) {
                    highestCount = count;
                    mostFrequent = current;
                }

            }
        }

        System.out.println("Most Frequent Number : " + mostFrequent);
        System.out.println("Frequency : " + highestCount);
    }

    public static void localMaximum(int[][] matrix) {

        for (int row = 1; row < matrix.length - 1; row++) {

            for (int col = 1; col < matrix[row].length - 1; col++) {

                int current = matrix[row][col];

                if (current > matrix[row - 1][col]
                        && current > matrix[row + 1][col]
                        && current > matrix[row][col - 1]
                        && current > matrix[row][col + 1]) {

                    System.out.printf(
                            "%d at (%d,%d)%n",
                            current,
                            row,
                            col
                    );
                }

            }
        }
    }

    public static void firstDuplicate(int[][] matrix) {

        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < matrix[row].length; col++) {

                int current = matrix[row][col];

                for (int i = row; i < matrix.length; i++) {

                    int start = (i == row) ? col + 1 : 0;

                    for (int j = start; j < matrix[i].length; j++) {

                        if (matrix[i][j] == current) {

                            System.out.println("First Duplicate : " + current);
                            return;

                        }

                    }

                }

            }

        }

        System.out.println("No Duplicate");
    }
}
