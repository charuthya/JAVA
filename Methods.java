import java.util.Scanner;
public class Methods
{
    static void add(int a,int b,int c)
    {
        System.out.println("Add : " +(a+b+c));
    }
    public static void main(String args[])
    {
      Scanner in = new Scanner(System.in);
      System.out.println("Enter Value 1 : ");
      int i=in.nextInt();
      System.out.println("Enter Value 2 : ");
      int j=in.nextInt();
      System.out.println("Enter Value 3: ");
      int k=in.nextInt();
      add(i,j,k);

    }
}