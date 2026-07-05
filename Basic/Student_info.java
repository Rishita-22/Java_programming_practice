import java.util.*;

class BooleanInput {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: "); //s.nextLine() needs to 
        String name = sc.nextLine();

        System.out.print("Enter Marks (out of 100): ");
        int marks = sc.nextInt();

        System.out.print("Enter Gender (M/F): ");
        char gender = sc.next().charAt(0);

        System.out.print("Enter Pass status (true/false): ");
        boolean pass = sc.nextBoolean(); // takes true or false directly

        // Output
        System.out.println("\n----- Student Details -----");
        System.out.println("Name    : " + name);
        System.out.println("Roll No : " + roll);
        System.out.println("Marks   : " + marks);
        System.out.println("Gender  : " + gender);
        System.out.println("Pass Status (boolean) : " + pass);
        System.out.println("Result  : " + (pass ? "Pass" : "Fail"));
    }
}