import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SetExample2 {
    public static void main(String[] args) {
        Set<Integer> s= new LinkedHashSet<Integer>();
        s.add(4);
        s.add(2);
        s.add(7);
        s.add(1);
        s.add(2);
        s.add(9);
        System.out.println(s);
        System.out.println(s.contains(2));
        
        System.out.println(s.size());
        System.out.println(s.isEmpty());
        s.clear();
        System.out.println(s);

    }
    
}
