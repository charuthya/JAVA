import java.util.Arrays;
public class ArrayMethods1{
public static void main(String args[])
{
    // String [] str1={"charu", "kishore","santhiya","santhosh","seetha","santhi","brindha"};
    // String [] str2={"cars","bikes","fruits","vegetables","animals"};

    char[] ch1={'a','b','c','d','e','h','x','y'};
    char[] ch2={'i','k','l','m','n'};

    // System.out.println(Arrays.toString(str1));

    // System.out.println(str1.length);

    // str1[4]="ram";
    // System.out.println(Arrays.toString(str1));

    // Arrays.sort(str2);
    // System.out.println(Arrays.toString(str2));

    // Arrays.sort(str1);
    // System.out.println(Arrays.toString(str1));

    // System.out.println(Arrays.equals(str1, str2));
    // System.out.println(Arrays.binarySearch(str1, "santhiya"));



    System.out.println(Arrays.toString(ch1));

    System.out.println(ch1.length);

    ch1[5]='f';
    ch1[6]='g';
    System.out.println(Arrays.toString(ch1));

    Arrays.sort(ch1);
    System.out.println(Arrays.toString(ch1));


    System.out.println(Arrays.equals(ch1, ch2));
    System.out.println(Arrays.binarySearch(ch2, 'k'));

   

}
 
}