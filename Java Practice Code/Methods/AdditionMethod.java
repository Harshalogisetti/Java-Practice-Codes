import java.util.Scanner;

class AdditionMethod {
    public static int add(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int a = sc.nextInt();

        System.out.print("Enter another Number : ");
        int b = sc.nextInt();

        System.out.println("Sum : " + add(a,b));

        sc.close();
    }
}
