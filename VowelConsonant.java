import java.util.Scanner;
public class VowelConsonant {
    public static void main(String [] args)
    {
        char ch;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character:");
        ch  = sc.next().charAt(0);
        if(ch=='a'|| ch=='i'|| ch=='o'|| ch=='u'|| ch=='e')
        {
            System.out.println(ch+"is vowel");
        }
        else
        {
            System.out.println(ch+"is consonant");
            sc.close();
        }
    }
}
