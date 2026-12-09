package Task10;

public class Bruteforce {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int k = 2;

        k = k % arr.length;

        for (int r = 0; r < k; r++) {

            int last = arr[arr.length - 1];

            for (int j = arr.length - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }

            arr[0] = last;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}