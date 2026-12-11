package Day3;
import java.util.*;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        // 1. Adding elements
        arr.add(10);                  // [10]
        arr.add(20);                  // [10, 20]
        System.out.println(arr.add(30)); // prints true -> [10, 20, 30]
        arr.add(1, 15);               // inserts 15 at index 1 -> [10, 15, 20, 30]

        // 2. Accessing & Updating
        System.out.println(arr.get(2)); // gets element at index 2 -> 20
        arr.set(2, 25);                 // replaces index 2 with 25 -> [10, 15, 25, 30]

        // 3. Searching & Checking
        System.out.println(arr.contains(25));     // true
        arr.add(10);                              // [10, 15, 25, 30, 10]
        System.out.println(arr.indexOf(10));      // first index -> 0
        System.out.println(arr.lastIndexOf(10));  // last index -> 4
        System.out.println(arr.size());           // total elements -> 5
        System.out.println(arr.isEmpty());        // false

        // 4. Removing elements
        arr.remove(1);                  // removes by INDEX (removes 15) -> [10, 25, 30, 10]
        arr.remove(Integer.valueOf(30)); // removes by OBJECT (removes 30) -> [10, 25, 10]

        // 5. Bulk Operations (addAll, retainAll, removeAll)
        ArrayList<Integer> otherList = new ArrayList<>(Arrays.asList(10, 50, 60));
        arr.addAll(otherList);          // adds all from otherList -> [10, 25, 10, 10, 50, 60]
        arr.retainAll(otherList);       // keeps ONLY elements also in otherList -> [10, 10, 10, 50, 60]
        arr.removeAll(Arrays.asList(10)); // removes ALL occurrences of 10 -> [50, 60]

        // 6. Sorting
        arr.add(20);                    // [50, 60, 20]
        Collections.sort(arr);          // sorts ascending -> [20, 50, 60]
        // Or: arr.sort(null);

        // 7. Looping with a for loop
        for (int num : arr) {
            System.out.print(num + " "); // prints: 20 50 60
        }

        // 8. Clearing
        arr.clear();                    // removes everything -> []
        System.out.println("\nIs empty after clear: " + arr.isEmpty()); // true
    }
}
