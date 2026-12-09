package Task14;

public class Optimized {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};

        int n = a.length;
        int m = b.length;

        int[] result = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare elements from both arrays
        while (i < n && j < m) {

            if (a[i] < b[j]) {
                result[k] = a[i];
                i++;
            } else {
                result[k] = b[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from A
        while (i < n) {
            result[k] = a[i];
            i++;
            k++;
        }

        // Copy remaining elements from B
        while (j < m) {
            result[k] = b[j];
            j++;
            k++;
        }

        System.out.print("Merged Array: ");

        for (int x = 0; x < result.length; x++) {
            System.out.print(result[x] + " ");
        }
    }
}