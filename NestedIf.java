import java.util.Scanner;
public class NestedIf {
    public static void main(String[] args)
     {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a interger 1:");
        int a=sc.nextInt();
        System.out.println("Enter a interger 1:");
        int b=sc.nextInt();
        System.out.println("Enter a interger 1:");
        int c=sc.nextInt();
        System.out.println("Enter a interger 1:");
        int d=sc.nextInt();

        if(a>b)
        {
            if(a>c)
            {
                if(a>d){
                  System.out.println(a+ " is Greater among all three numbers");
                }
                else{
                    System.out.println(d+ " is Greater");
                }
            }
            else 
            {
              System.out.println(c+" is greater");
            }
        }
        else if(b>c)
        {
            if(b>d)
            {
                System.out.println(b+ " is Greater among all three numbers");
            }
            else{
                System.out.println(d+ " is Greater");
            }
        }
        else if(c>d)
        {
            System.out.println(c+" is Greater among all three numbers");
        }
        else
        {
            System.out.println(d+ " is Greater among all three numbers");
        }
        sc.close();
    }

    
}
