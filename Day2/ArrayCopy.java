package Day2;
import java.util.Arrays;

public class ArrayCopy {
    public static void main(String[] args){
        int[] a = { 10, 20, 30, 40};
        int[] b = { 0, 0, 0, 0};
        System.arraycopy(a, 1, b, 0, 3);
        System.out.println(Arrays.toString(b));
    }
}
/*
System.arraycopy( arraytocopyfrom, starting index from A, copt to which array, starting index, total elemts to copy) 
outofbound error if last no. of elements 
Arrays.equal(arr1, arr2);
*/