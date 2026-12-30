import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class SetExample {

public static void main(String[]args){
    Set <Integer> s = new HashSet<Integer>();
    s.add(4);
    s.add(2);
    s.add(7);
    s.add(1);
    s.add(2);
    s.add(9);

    System.out.println(s);

    for(Integer i:s){
        System.out.println(i);
    }

    s.remove(4);
    System.out.println(s);
    
}

}
    

