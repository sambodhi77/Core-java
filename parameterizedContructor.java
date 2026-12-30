import java.util.Scanner;

public class parameterizedContructor {
    int n1,n2;
    parameterizedContructor(int a, int b){
        n1=a;
        n2=b;
    }
        void add(){
            System.out.println("sum="+(n1+n2));
        }
            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter a two number:");
                int a= sc.nextInt();
                int b = sc.nextInt();
                parameterizedContructor obj = new parameterizedContructor(a,b);
                obj.add();
                sc.close();

            }

        
    }
    
    





    
