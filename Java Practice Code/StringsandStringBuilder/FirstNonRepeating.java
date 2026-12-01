import java.util.Scanner;

class FirstNonRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String : ");

        String input = sc.nextLine().trim();

        while (input.isEmpty()) {
            System.out.println("Please Enter a Valid String : ");
            input = sc.nextLine().trim();
        }

        int n = input.length();

        for (int i = 0; i < n; i++) {
            char ch1 = input.charAt(i); 
            int count = 0;

            for (int j = 0; j < n; j++) {
                char ch2 = input.charAt(j);
                if (ch1 == ch2) {
                    count++;
                }
            }

            if (count == 1) {
                System.out.println("First Non Repeating Character : " + ch1);
                sc.close();
                return;
            }
        }
        System.out.println("No Non Repeating Character is Found");
        sc.close();
    }
}
