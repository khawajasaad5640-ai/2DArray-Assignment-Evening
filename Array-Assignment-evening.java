import java.util.Scanner;

class MatrixAssignment {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter number of rows and columns:");
        int rows = input.nextInt();
        int columns = input.nextInt();

        int[][] matrix = new int[rows][columns];

        for (int matrixNumber = 1; matrixNumber <= 2; matrixNumber++) {

            System.out.println("\nEnter values for Matrix " + matrixNumber + ":");

            // Taking input
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    System.out.print("Element [" + i + "][" + j + "] : ");
                    matrix[i][j] = input.nextInt();
                }
            }

            // Printing matrix
            System.out.println("\nMatrix " + matrixNumber + " is:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("\nResults for Matrix " + matrixNumber + ":");

            // Row sums
            for (int i = 0; i < rows; i++) {
                int rowSum = 0;
                for (int j = 0; j < columns; j++) {
                    rowSum = rowSum + matrix[i][j];
                }
                System.out.println("Sum of Row " + (i + 1) + " = " + rowSum);
            }

            // Column sums
            for (int j = 0; j < columns; j++) {
                int columnSum = 0;
                for (int i = 0; i < rows; i++) {
                    columnSum = columnSum + matrix[i][j];
                }
                System.out.println("Sum of Column " + (j + 1) + " = " + columnSum);
            }

            // Diagonal sums (only for square matrix)
            if (rows == columns) {
                int mainDiagonal = 0;
                int secondaryDiagonal = 0;

                for (int i = 0; i < rows; i++) {
                    mainDiagonal += matrix[i][i];
                    secondaryDiagonal += matrix[i][columns - 1 - i];
                }

                System.out.println("Sum of Forward Diagonal = " + mainDiagonal);
                System.out.println("Sum of Reverse Diagonal = " + secondaryDiagonal);
            } else {
                System.out.println("Diagonal sum not possible (Not a square matrix).");
            }
        }

        input.close();
    }
}