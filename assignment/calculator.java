// calculator 

import java.util.Scanner;

class Calculator {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number 1:-'+', 2:-'-',3:-'*',4:-'/',5:-'remainder',6:-'square root' : ");
        int choice = sc.nextInt();

        switch(choice) {
            case 1:{ System.out.println("Enter first_digit: ");
                    int a = sc.nextInt();
                    System.out.println("Enter second digit: ");
                    int b = sc.nextInt();
                    System.out.println("Result = " + (a + b));
                    break;
                }
            case 2: {System.out.println("Enter first_digit: ");
                    int a = sc.nextInt();
                    System.out.println("Enter second digit: ");
                    int b = sc.nextInt();
                     System.out.println("Result = " + (a - b));
                    break;
                    
                }
            case 3: {System.out.println("Enter first_digit: ");
                    int a = sc.nextInt();
                    System.out.println("Enter second digit: ");
                    int b = sc.nextInt();
                     System.out.println("Result = " + (a * b));
                    break;
                }
            case 4: {System.out.println("Enter first_digit: ");
                    int a = sc.nextInt();
                    System.out.println("Enter second digit: ");
                    int b = sc.nextInt();

                    if (b == 0) {
                        System.out.println("Error: Division by zero is not allowed !");
                    }
                    else{
                        int result = b/a;
                        System.out.println("Result = " + (a / b));
                    }
                    break;
                }
            case 5: {System.out.println("Enter first_digit: ");
                    int a = sc.nextInt();
                    System.out.println("Enter second digit: ");
                    int b = sc.nextInt();
                    System.out.println("Result = " + (a % b));
                    break;
                }
            case 6: {System.out.println("Enter first_digit: ");
                    int n = sc.nextInt();

                    if (n < 0) {
                        System.out.println("Error: square root of negative number not allowed!");
                    }
                    else {
                        System.out.println("Result = " + Math.sqrt(n));
                    }
                    break;
                }
            default: System.out.println("Invalid choice");
        }
        sc.close();
    }
}
