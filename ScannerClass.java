import java.util.Scanner;
public class ScannerClass
{
 public static void main(String[] args) 
	{
		System.out.print("Enter a integer value: ");
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		System.out.println("Enter a float value: ");
		float f=sc.nextFloat();
		System.out.println("Enter a boolean value: ");
		boolean b=sc.nextBoolean();
		System.out.println("Enter a double value; ");
		double d= sc.nextDouble();
		System.out.println("Enter a long value: ");
		long l=sc.nextLong();
		System.out.println("Enter a String: ");
		String s =sc.next();
		// sc.nextLine();
		// // System.out.println(s);
		// char c=sc.next().charAt(0);
		// sc.nextLine();
		System.out.println("Enter a Sentence: ");
		String s1= sc.nextLine();

		System.out.println(f);
		System.out.println(b);
		System.out.println(d);
 	    System.out.println(l);
		// c

		

}
}

