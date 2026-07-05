import java.util.*;

class SimpleInterest {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Principal, Rate of Interest, and Time (in years): ");
        float P = sc.nextFloat();
        float R = sc.nextFloat();
        float T = sc.nextFloat();

        float SI = (P * R * T) / 100;

        System.out.println("Principal = " + P);
        System.out.println("Rate of Interest = " + R);
        System.out.println("Time = " + T);
        System.out.println("Simple Interest = " + SI);
    }
}
