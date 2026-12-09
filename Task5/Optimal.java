package Task5;

public class Optimal {
    public static void main(String[] args) {

        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int currentSum = arr[0];
        int maxSum = arr[0];

        int start = 0;
        int end = 0;
        int tempStart = 0;

        int i = 1;

        while (i < arr.length) {

            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                tempStart = i;
            } else {
                currentSum += arr[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }

            i++;
        }

        System.out.println("Maximum Subarray Sum: " + maxSum);

        System.out.print("Subarray: ");
        i = start;

        while (i <= end) {
            System.out.print(arr[i] + " ");
            i++;
        }
    }
}