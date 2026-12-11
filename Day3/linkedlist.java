package Day3;
import java.util.*;
public class linkedlist {
    public static void main(String[] args){
        List<Integer> a = new LinkedList<>();
        a.add(28);
        a.add(10);
        a.add(19);
        a.add(2, 28);
        
        a.get(1);
        a.set(2, 2);
        System.out.println(restainAll(a));
        System.out.println(a.lastIndexOf(28));
        System.out.println(a);
        


    }
    
}
