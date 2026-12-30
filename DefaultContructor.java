public class DefaultContructor
{
    int n1, n2;
    DefaultContructor()
    {
        n1 = 20;
        n2 = 30;
    }

    // Method
    void add()
    {
        System.out.println("Sum = " + (n1 + n2));
    }

    public static void main(String[] args)
    {
        DefaultContructor obj = new DefaultContructor();

        obj.add();
    }
}