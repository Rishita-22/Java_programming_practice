import java.util.Scanner;

class PentagonalRange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt(); 
        int end = sc.nextInt();  

        System.out.println("Pentagonal numbers from " + start + " to " + end + ":");

        for (int n = start; n <= end; n++) {
            int p = n * (3 * n - 1) / 2;
            System.out.print(p + " ");
        }
    }
}
