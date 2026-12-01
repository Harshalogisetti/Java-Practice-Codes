import java.util.Scanner;
class LengthofString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");

        String abc = sc.nextLine();
        System.out.print("String: " + abc);

        int length = abc.length();
        System.out.print("\nThe Length of a String is: " +length);

        System.out.println("\nThe Character of a String : ");
        for (int i = 0; i < length; i++) {
            System.out.println(abc.charAt(i));
        }
        sc.close();
    }
}
