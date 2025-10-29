import java.util.Arrays;
import java.util.Scanner;

public class ArrayMethods {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int size = in.nextInt();
        int []array = new int[size];

        System.out.println("Enter the arrray values: ");
        for(int i=0;i< size; i++)
        {
            System.out.print("Element " + (i + 1) + ": ");
            array[i] = in.nextInt();
        }
        for(int i=0;i<size;i++)
        {
            System.out.println(array[i]);
        }
        System.out.println(array);
        // int [] arr={1,2,3,4,5,6,7,8,9,10,20,0};
        // int [] arr1={1,2,3,4,5,6,};

        // System.out.println((arr[0]));

        // System.out.println(Arrays.toString(arr));

        // System.out.println(arr.length);

        // arr[2]=44;
        // System.out.println(Arrays.toString(arr));

        // Arrays.sort(arr);
        // System.out.println(Arrays.toString(arr));

        // System.out.println(Arrays.equals(arr,arr1));

        // System.out.println( Arrays.binarySearch(arr,44));
        
    }
    
}
