import java.util.Scanner;
class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int no1 = sc.nextInt();
        System.out.println("Enter another number: ");
        int no2 = sc.nextInt();
        if(no1 == no2) {
            System.out.println("both nos same");
        }
    }
}
