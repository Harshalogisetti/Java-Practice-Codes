import java.util.Scanner;
class CharacterFrequency {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");

        String input = sc.nextLine().trim();

        while (input.isEmpty()) {
            System.out.println("Please Enter a Valid String : ");
            input = sc.nextLine().trim();
        }

        int n = input.length();
        boolean visited [] = new boolean[n];

        System.out.println("\nCharacter | Frequency");
        for ( int i = 0; i < n; i++ ) {
            if(visited[i]) {
                continue;
            }
            char ch1 = input.charAt(i);
            int count = 1;

            for ( int j = i + 1; j < n; j++ ) {
                char ch2 = input.charAt(j);
                if( ch1 == ch2 ){
                    visited[j] = true;
                    count++;
                }
            }

            System.out.println("      "  + ch1 +  "   |   "  + count + "      ");
        }
        sc.close();
    }    
}
