import java.util.Scanner;

class DiagonalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of Rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of Columns: ");
        int cols = sc.nextInt();

        if (rows != cols) {
            System.out.println("Diagonal sum requires a square matrix (rows must equal columns).");
            sc.close();
            return;
        }

        int[][] matrix = new int[rows][cols];
        int primarySum = 0;
        int secondarySum = 0;

        System.out.println("Enter the Elements in Matrix: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < rows; i++) {
            primarySum += matrix[i][i];    
            secondarySum += matrix[i][rows - 1 - i];
        }

        System.out.println("Primary Diagonal Sum: " + primarySum);
        System.out.println("Secondary Diagonal Sum: " + secondarySum);

        sc.close();
    }
}
