package Day2;
public class rm_duplicate {
    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 2, 3, 4};

        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (j == 0 || arr[i] != arr[j - 1]) {
                arr[j] = arr[i];
                j++;
            }
        }

        for (int i = 0; i < j; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nUnique elements: " + j);
    }
}