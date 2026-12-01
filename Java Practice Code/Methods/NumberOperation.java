import java.util.Scanner;
class NumberOperation {

    public static boolean isEven(int num){
        if ( num % 2 ==  0 ){
            return true;
        }else{
            return false;
        }
    }
    public static boolean isPrime(int num){
        if ( num <= 1){
            return false;
        }
        for ( int i = 2; i < num; i++){
            if ( num % i == 0){
                return false;
            }
        }
        return true;
    }
    public static int factorial(int num){
        int fact = 1;
        for (int i = 1; i <= num; i++){
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  a Number : ");
        int num = sc.nextInt();

        System.out.println("Is the Number Even : " +isEven(num));
        System.out.println("Is the Number Prime : " +isPrime(num));
        System.out.println("Factorial of a Number : " +factorial(num));
    }
}
