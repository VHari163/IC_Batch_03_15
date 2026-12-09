package Task12;

public class Optimized {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        int n = arr.length;

        long[] result = new long[n];

        long prefix = 1;

        // Calculate prefix products
        for (int i = 0; i < n; i++) {

            result[i] = prefix;
            prefix *= arr[i];
        }

        long suffix = 1;

        // Multiply suffix products
        for (int i = n - 1; i >= 0; i--) {

            result[i] *= suffix;
            suffix *= arr[i];
        }

        System.out.print("Result: ");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}