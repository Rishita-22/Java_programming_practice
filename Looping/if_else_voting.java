// take a person age form keyboad check person is eligbilable voteing or not

import java.util.Scanner;
class Test
{
    public static void main(String arg[])
    {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter a age : ");
       int A=sc.nextInt();
       if(A<18)
         System.out.println("not eligible for voting");
       else
         System.out.println("eligible for voting");
    }
}