import java.util.Scanner;

class RemoveSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String input = sc.nextLine();

        while (input.trim().isEmpty()) {
            System.out.print("Please Enter a Valid String: ");
            input = sc.nextLine();
        }

        String result = "";

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == ' ') {
                continue;
            }
            result = result + ch;
        }

        System.out.println("String without spaces: " + result);
        sc.close();
    }
}
