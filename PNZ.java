import java.util.Scanner;
public class PNZ {

    public static void main(String args[]){
        int n;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number:");
        n = in.nextInt();
        if(n>0)
        {
            System.out.println(n+ " is Positive Number");
        }
        else if(n<0){
            System.out.println(n+ " is Negative Number");
        }
        else
        {
            System.out.println(n+ " is Zero");
        }

    }
     
}
