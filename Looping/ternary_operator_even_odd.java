import java.util.Scanner;
class Test {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int no = sc.nextInt();
        
        String msg = (no % 2 == 0) ? "Even" : "Odd";
        System.out.println(msg);
    }
}
