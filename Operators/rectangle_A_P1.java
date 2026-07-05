import java.util.*;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter rectangle length and breadth-");

		int L=sc.nextInt(),B=sc.nextInt();
		System.out.println("Length of the rectangle="+L);
		System.out.println("Breadth of the rectangle="+B);
		System.out.println("Area of the rectangle="+L*B);
		System.out.println("Perimeter of the retangle="+2*(L+B));
	}
}