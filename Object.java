import java.util.Scanner;
public class Object {

        public byte By(byte b,byte c)
        {
            return (byte) (b % c);
        }
        public short Short(short s,short t)
        {
            return (short) (s^t);
        }
        public int I(int i,int j)
        {
            return i+j;
        }
        public float F(float f,float g)
        {
         return f*g;
        }
        public double D(double d,double e)
        {
            return d-e;
        }
        public long L(long l,long m)
        {
         return l/m;
        }
        public boolean B(boolean b)
        {
         return b;
        }
        public char C(char c)
        {
         return c;
        }
         public String S(String name)
        {
            return "Hello " +name;
        }
        
    public static void main(String[] args) 
    {
        int a,b;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter value1 : ");
        a=in.nextInt();
        System.out.println("Enter value2 : ");
        b=in.nextInt();

        Object ob=new Object();

        System.out.println("Byte Modulo : " +ob.By((byte)a,(byte)b));
        System.out.println("Short Power : " +ob.Short((short )2,(short)3));
        System.out.println("Interger Addition : " +ob.I(a,b));
        System.out.println("Double Subraction : " +ob.D(a,b));
        System.out.println("Float Multiplication : "+ob.F(10,20));
        System.out.println("Character : " +ob.C('K'));
        System.out.println("String Name : " +ob.S("Charu"));
        System.out.println("Long Division : " +ob.L(400,10));
        System.out.println("Boolean  : " +ob.B(true));
        


    }
    
}
