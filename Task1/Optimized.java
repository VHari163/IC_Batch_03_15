package Task1;

import java.util.HashSet;

public class Optimized {
    public static void main(String[] args) {
        
        int[] arr = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {  //O(n)
            if (!seen.add(arr[i])) {
                duplicate.add(arr[i]);
            }
        }

        System.out.println("Duplicate Ids : "+duplicate);
        
    }
}
