import java.util.Scanner;
class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String Input = sc.nextLine().trim();

        while ( Input.isEmpty() ){
            System.out.println("Enter a Valid String : ");
            Input = sc.nextLine().trim();
        }
        int Count = 0;
        for ( int i = 0; i < Input.length(); i++ ) {
            if ( Input.charAt(i) != ' ' && (i == 0 || Input.charAt( i - 1 ) == ' ')){
                Count++;
            }
        }
        System.out.print(Count);

        sc.close();
    }
}
