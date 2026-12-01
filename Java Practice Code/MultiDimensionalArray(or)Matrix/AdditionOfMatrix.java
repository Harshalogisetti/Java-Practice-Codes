import java.util.Scanner;
class AdditionOfMatrix{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of Rows :");
        int rows = sc.nextInt();
        System.out.print("Enter number of Columns :");
        int cols = sc.nextInt();

        int matrix1[][] = new int[rows][cols];
        int matrix2[][] = new int[rows][cols];
        int sum[][] = new int[rows][cols];

        System.out.println("Enter the Elements of a First Matrix: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                matrix1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the Elements of a Second Matrix: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                matrix2[i][j] = sc.nextInt();
            }
        }

        System.out.println("Sum of Two Matrix: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                sum[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}