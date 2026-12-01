import java.util.Scanner;
class FindLargest {
    public static int largest(int num){

        Scanner sc = new Scanner(System.in);
        int arr[] = new int[num];

        System.out.println("Enter the Elements of an Array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        int largest = arr[0];

        for(int i = 1; i < num; i++){
            if ( largest < arr[i]){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");

        int num = sc.nextInt();

        System.out.println("Largest Element in the array: " +largest(num));

    }
}
