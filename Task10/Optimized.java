package Task10;

public class Optimized {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int n = arr.length;
        int k = 2;

        k = k % n;

        // Reverse complete array
        int left = 0;
        int right = n - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        // Reverse first K elements
        left = 0;
        right = k - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        // Reverse remaining elements
        left = k;
        right = n - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}