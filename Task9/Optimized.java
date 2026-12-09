package Task9;

import java.util.HashSet;

public class Optimized {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        int maxLength = 0;
        int start = 0;

        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                if (count > maxLength) {
                    maxLength = count;
                    start = num;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = start; i < start + maxLength; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\nLength: " + maxLength);
    }
}