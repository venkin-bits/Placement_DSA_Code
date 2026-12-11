package Day2;
import java.util.Arrays;
public class ok {
    public static void main(String[] args) {
        /*
        int[] a = { 10,20, 30, 40};
        int sum = Arrays.stream(a).sum();
        System.out.println(sum);
    */

        /*

        int[] a = {40, 10, 30, 20};
        int min = Arrays.stream(a).min().orElse(0);
        int max = Arrays.stream(a).max().orElse(0);
        double avg = Arrays.stream(a).average().orElse(0);
        System.out.println(min);
        System.out.println(max);
        System.out.println(avg);

        */

        int[] a = { 1,2,3,4,5,6};
        long count = Arrays.stream(a).filter(x -> x %2 != 0).count();
        System.out.println(count);  
        
        

    }
}

// Arrays.stream(Arr_name).sum - finds sum of elements in array
// Arrays.stream(Arr_name).min - finds minimum element