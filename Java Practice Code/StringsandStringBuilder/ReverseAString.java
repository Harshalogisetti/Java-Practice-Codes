import java.util.Scanner;

class ReverseAString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Using a loop
        System.out.print("Enter a String: ");
        String firstInput = sc.nextLine();
        String rev = "";

        for (int i = firstInput.length() - 1; i >= 0; i--) {
            rev += firstInput.charAt(i);
        }
        System.out.println("Original String : " + firstInput);
        System.out.println("Reversed String : " + rev);

        // 2. Using StringBuilder
        System.out.print("\nEnter Another String : ");
        String secondInput = sc.nextLine();
        StringBuilder sb = new StringBuilder(secondInput);
        sb.reverse();
        String Reversed = sb.toString();
        System.out.println("Reversed String Using String Builder : " + Reversed);

        sc.close();
    }
}
