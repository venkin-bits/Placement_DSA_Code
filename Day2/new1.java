package Day2;

import java.util.Arrays;

public class new1 {
    public static void main(String[] args){
        int[] arr = { 10, 20, 30, 40, 50};
        int i = 0, j = arr.length-1, temp = 0;

        while( i < j){
            arr[j] = arr[i] + arr[j];
            arr[i] = arr[j] - arr[i];
            arr[j] = arr[j] - arr[i];
            i++;
            j--;
        }
        System.out.println(Arrays.toString(arr));
        }
}
