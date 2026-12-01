import java.util.Scanner;
class StringPalindrome {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String : ");
        String Input = sc.nextLine().trim();
        

        while(Input.isEmpty()){
            System.out.print("Enter a Valid String : ");
            Input = sc.nextLine().trim();
        }

        String Original = Input;
        String Reversed = "";

        for (int i = Input.length() - 1; i >= 0; i--) {
            Reversed += Input.charAt(i);
        }
        System.out.print("Reversed : " + Reversed);

        if(Original.equalsIgnoreCase(Reversed)){
            System.out.println("\nThe Entered String is a Palindrome ");
        }else{
            System.out.println("\nThe Entered String is Not a Palindrome");
        }
        sc.close();
    }
}
