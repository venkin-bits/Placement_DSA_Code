package Day2;

import java.util.Arrays;

public class CopyArray {
    public static void main(String[] args){
        int[] a = { 10, 20, 30, 40, 50};
        int[] b = Arrays.copyOf(a, 7);
        int[] c = Arrays.copyOfRange(a, 1, 4);
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));

    }
}

