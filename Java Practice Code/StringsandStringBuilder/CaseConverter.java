
import java.util.Scanner;
class CaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String : ");
        String input = sc.nextLine().trim();

        while (input.isEmpty()) {
            System.out.print("Enter a Valid String : ");
            input = sc.nextLine().trim();
        }

        String upper = "";
        String lower = "";

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if( ch >= 'a' && ch <= 'z') {
                upper += (char) (ch - 32);
            }else {
                upper += ch;
            }

            if( ch >= 'A' && ch <= 'Z') {
                lower += (char) ( ch + 32 );
            }else {
                lower += ch;
            }
        }

        System.out.println("Original  : " + input);
        System.out.println("Uppercase : " + upper);
        System.out.println("Lowercase : " + lower);

        sc.close();
    }
}
