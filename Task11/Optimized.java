package Task11;

import java.util.ArrayDeque;
import java.util.Deque;

public class Optimized {
    public static void main(String[] args) {

        int[] arr = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        Deque<Integer> dq = new ArrayDeque<>();

        int[] result = new int[arr.length - k + 1];

        for (int i = 0; i < arr.length; i++) {

            // Remove expired indices
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements from the back
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // Store maximum after first window is complete
            if (i >= k - 1) {
                result[i - k + 1] = arr[dq.peekFirst()];
            }
        }

        System.out.print("Maximum values: ");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}