import java.util.Scanner;
class Reverse {
    public static String reverse(String input){
        String rev = " ";
        for(int i = input.length()- 1; i >= 0; i--){
            char ch = input.charAt(i);
            rev += ch;
        }
        return rev;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String ");
        String input = sc.nextLine();
        System.out.println("Reversed String : " +reverse(input));
    }
}
