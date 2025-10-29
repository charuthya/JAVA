public class exercise {
    public static void main(String[] args) {
        int [] num={2,4,1,4,5};
        int bigger=num[0];
        int total=0;

        for(int i=0; i<num.length; i++)
        {
            // if(num[i]>bigger)
            // {
            //  bigger=num[i];
            // }
    
            total=total+num[i];
          
        }
        // System.out.println("The greatest value is:"+bigger);
        System.out.println("Total value is: " +total);
    }
}
