import java.lang.annotation.ElementType;
import java.util.Scanner;
public class forloop{

public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter size: ");
    // int a=in.nextInt();
    //  for(int i=0;i<=a;i++)
    // {
    //     System.out.println(i);
    // }
    // for(int i=a;i>=0;i--)
    // {
    //     System.out.println(i);
    // }
    // int[] arr ={10, 20, 30, 40, 50};
    // for(int i=0;i<=arr.length-1;i++)
    // {
    //     System.out.println(arr[i]);
    // }
    int size=in.nextInt();
    int[] array = new int[size];

    for(int i=0;i<size;i++)
    {
        System.out.println("Value " +(i+1)+" :" );
        array[i]= in.nextInt();
    }
 
  for(int i=0;i<size;i++)
    {

        System.out.println(array[i]);
    }
    System.out.println(array);

    // int[] arr1 ={10, 20, 30, 40, 50};
    // for(int i=arr1.length-1;i>=0;i--)
    // {
    //     System.out.println(arr1[i]);
    // }
    
  in.close();
}
}
