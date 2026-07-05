import java.util.Scanner;

class ArmstrongNoTemp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int count = 0, sum = 0;

        
        for (int i = num; i != 0; i /= 10) {
            count++;
        }

        
        for (int i = num; i != 0; i /= 10) {
            int digit = i % 10;
            sum += Math.pow(digit, count);
        }

        if (sum == num)
            System.out.println("Armstrong number");
        else
            System.out.println("Not an Armstrong number");
    }
}
