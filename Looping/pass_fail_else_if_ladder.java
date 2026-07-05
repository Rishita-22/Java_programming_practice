import java.util.Scanner;

class Test {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 marks: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();

        int total = m1 + m2 + m3 + m4 + m5;
        double avg = total / 5.0;

        System.out.println("Total Marks = " + total);
        System.out.println("Average Marks = " + avg);

        // check if student failed (any subject < 30)
        if (m1 < 30 || m2 < 30 || m3 < 30 || m4 < 30 || m5 < 30) {
            System.out.println("Result = Fail");
        }
        else if (avg >= 90) {
            System.out.println("Grade = O");
        }
        else if (avg >= 70) {
            System.out.println("Grade = A");
        }
        else if (avg >= 50) {
            System.out.println("Grade = B");
        }
        else if (avg >= 30) {
            System.out.println("Grade = C");
        }
        else {
            System.out.println("Result = Fail");
        }
    }
}
