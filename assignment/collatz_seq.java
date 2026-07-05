import java.util.Scanner;

class CollatzLength {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Enter a positive number: ");
            n = sc.nextInt();
        } while (n <= 0);

        int count = 0;
        int temp = n;

        System.out.print("Collatz sequence: ");

        while (temp != 1) {
            System.out.print(temp + " ");
            if (temp % 2 == 0)
                temp = temp / 2;
            else
                temp = 3 * temp + 1;
            count++;
        }

        System.out.println(1);
        System.out.println("Collatz length = " + count);
    }
}
