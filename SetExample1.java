import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class SetExample1 {
    public static void main(String[] args) {
        Set<Integer> s= new HashSet<>();
        s.add(4);
        s.add(2);
        s.add(7);
        s.add(1);
        s.add(2);
        s.add(9);
        System.out.println(s);
        List<Integer> List = new ArrayList<Integer>();

        List.add(9);
        List.add(2);
        List.add(7);
        List.add(1);
        System.out.println(List);
        System.out.println(s.containsAll(List));
        s.addAll(List);
        System.out.println(s);
        s.addAll(s);
        System.out.println(s);
        System.out.println(List);

    }
    
}
