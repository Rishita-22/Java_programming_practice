// Write a program in Java that takes an integer (1–7) as input and prints the corresponding day of the week (1 → Monday, 2 → Tuesday, …, 7 → Sunday).

import java.util.Scanner;

class DayOfWeek {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number [1(mon)-7(sun)] for the day of the week:");
        int day = sc.nextInt();

        switch(day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid day number");
        }
    }
}
