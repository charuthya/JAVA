import java.util.Arrays;

public class ArrayMethods {
     public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6,7,8,9,10,20,0};
        int [] arr1={1,2,3,4,5,6,};

        System.out.println((arr[0]));

        System.out.println(Arrays.toString(arr));

        System.out.println(arr.length);

        arr[2]=44;
        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        System.out.println(Arrays.equals(arr,arr1));

        System.out.println( Arrays.binarySearch(arr,44));
        
    }
    
}
