import java.util.Scanner;

class Test2 {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose shape: 1.Square  2.Rectangle  3.Circle");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Enter side of square: ");
            int side = sc.nextInt();
            System.out.println("Area of square = " + (side * side));
        }
        else if (choice == 2) {
            System.out.println("Enter length and breadth: ");
            int l = sc.nextInt(), b = sc.nextInt();
            System.out.println("Area of rectangle = " + (l * b));
        }
        else if (choice == 3) {
            System.out.println("Enter radius of circle: ");
            double r = sc.nextDouble();
            System.out.println("Area of circle = " + (3.1416 * r * r));
        }
        else {
            System.out.println("Invalid choice");
        }
    }
}
