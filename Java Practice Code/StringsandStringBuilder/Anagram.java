import java.util.Scanner;

class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine().trim();
        while (s1.isEmpty()) {
            System.out.print("Enter a valid first string: ");
            s1 = sc.nextLine().trim();
        }

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine().trim();
        while (s2.isEmpty()) {
            System.out.print("Enter a valid second string: ");
            s2 = sc.nextLine().trim();
        }

        if (s1.length() != s2.length()) {
            System.out.println("Not Anagrams");
            sc.close();
            return;
        }

        int[] count = new int[256];

        for (int i = 0; i < s1.length(); i++) {
            char ch1 = s1.charAt(i);
            count[ch1]++;

            char ch2 = s2.charAt(i);
            count[ch2]--;
        }

        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) {
                System.out.println("Not Anagrams");
                sc.close();
                return;
            }
        }

        System.out.println("Anagrams");
        sc.close();
    }
}
