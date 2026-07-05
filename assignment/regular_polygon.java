import java.util.Scanner;

class RegularPolygon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();     // number of sides
        double s = sc.nextDouble(); // side length

        double area = (n * s * s) / (4 * Math.tan(Math.PI / n));

        System.out.println("Area = " + area);
    }
}
