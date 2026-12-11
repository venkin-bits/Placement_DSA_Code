package Day3;

import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        a.push(10);
        a.push(20);
        System.out.println(a);

        a.push(30);
        a.pop();
        System.out.println(a);

        int s = a.size();
        System.out.println(s);

        System.out.println(a.peek());

        //a.clear();
        //System.out.println(a.empty());

        System.out.println(a.contains(10));


    }
}
