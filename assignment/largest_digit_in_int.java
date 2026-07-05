import java.util.Scanner;

class LargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int max = 0;
        for (int i = num; i != 0; i /= 10) {
            int d = i % 10;
            if (d > max)
                max = d;
        }
        System.out.println("Largest digit = " + max);
    }
}
