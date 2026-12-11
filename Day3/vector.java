package Day3;
import java.util.*;

public class vector {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        System.out.println(a);

        a.add(1, 20);
        a.add(2, 30);
        System.out.println(a);

        System.out.println(a.get(1));

        //a.set(1, 30);
        //System.out.println(a);

        //a.remove(1);
        //System.out.println(a);

        //a.removeAll(a);
        //System.out.println(a);

        

    }}

