class InnerMethod{
    public int add(int a, int b)
    {
        return a+b;
    }
}
public class FileHandling{
public static void main(String[] args) {
    InnerMethod I = new InnerMethod();
    int sum =I.add(2,3);
    System.out.println("Sum : " +sum);
}
}