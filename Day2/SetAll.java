package Day2;
import java.util.Arrays;

public class SetAll {
    public static void main(String[] args){
        int[] a = new int[5];
        Arrays.setAll( a, i -> (i + 1)*10);
        System.out.println(Arrays.toString(a));
    }
}
//setAll( Arr_name, first_index (fuction operator) -> fn(i));   