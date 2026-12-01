import java.util.Scanner;
class DiffEqualOperations {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String : ");
        String input1 = sc.nextLine();
        System.out.println("Enter another String : ");
        String input2 = sc.nextLine();

        System.out.println("input 1 == input 2 : " + (input1 == input2));
        System.out.println("input 1 equals() to input 2 : " + input1.equals(input2));

        sc.close();
    }    
}
