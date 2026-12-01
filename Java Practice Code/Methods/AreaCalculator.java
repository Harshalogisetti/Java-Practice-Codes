import java.util.Scanner;
class AreaCalculator{
    public static double area (double radius) {
        return 3.14 * radius * radius;
    }
    public static int area (int length, int breadth){
        return length * breadth;
    }
    public static double area( double breadth, double height){
        return 0.5 * breadth * height;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the radius :");
        double radius = sc.nextDouble();

        System.out.println("Area of a Circle : " +area(radius));

        System.out.println("Enter the length and breadth of rectangle :");
        int length = sc.nextInt();
        int width = sc.nextInt();

        System.out.println(" Area of a Rectangle: " +area(length,width));

        System.out.println("Enter the breadth and height of Triangle :");
        double breadth = sc.nextDouble();
        double height = sc.nextDouble();

        System.out.println(" Area of a Triangle: " +area(breadth,height));

        sc.close();
    }
}
