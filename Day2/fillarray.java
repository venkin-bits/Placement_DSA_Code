package Day2;

import java.util.Arrays;

public class fillarray {
    public static void main(String[] args) {
        //int[] a = new int[4];
        int[] a = { 10 , 40 , 30, 20};
        Arrays.fill(a, 1, 4, 101);
        System.out.println(Arrays.toString(a));
    }
}

// Arrays.sort( Arr_name) sorts whole array
// Arrays.sort( Arr_name, start_index, ending_index ) used when to sort from perticular index to one another
// Array.binarySearch( Arr_name, Element to search)
//Arrays.fill( Arr_name,  element) - fills or replace everyelement with indexed element
// 