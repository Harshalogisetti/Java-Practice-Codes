import java.util.Scanner;
class Recursion{
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2); 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number for Factorial:");
        int num = sc.nextInt();
        System.out.println("Factorial of " + num + " is: " + factorial(num));

        System.out.println("\nEnter number of terms for Fibonacci series:");
        int count = sc.nextInt();
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < count; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        sc.close();
    }
}
