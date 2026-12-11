package Day2;

import java.util.Arrays;

public class sort {
    public static void main(String[] args) {
        int[] a = { 40, 10, 30, 20};
        int index  = Arrays.binarySearch(a, 30);
        System.out.println(index);
    }
}

// Arrays.sort( Arr_name) sorts whole array
// Arrays.sort( Arr_name, start_index, ending_index ) used when to sort from perticular index to one another
// Array.binarySearch( Arr_name, Element to search)