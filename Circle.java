import java.util.Scanner;
public class Circle
{
    int r;
    Scanner sc = new Scanner(System.in);
    void CalculateArea ()
    {
        System.out.println ("area of circle=" + 3.14 * r * r);
    }
    public static void main(String args[])
    {
        Circle C = new Circle();
        C.CalculateArea();
    }
    }