package Day2;
import java.util.*;
// find the count of targeted element in array
public class Q1 {
    public static void main(String[] args){
        int[] a = { 8, 3, 5, 3, 9, 3};
        long count = Arrays.stream(a).filter(x -> x == n).count();
        System.out.println(count);
    }
}
