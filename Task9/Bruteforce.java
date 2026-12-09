package Task9;

public class Bruteforce {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        int maxLength = 0;
        int start = 0;

        for (int i = 0; i < arr.length; i++) {

            int current = arr[i];
            int count = 1;

            while (true) {

                boolean found = false;

                for (int j = 0; j < arr.length; j++) {

                    if (arr[j] == current + 1) {
                        found = true;
                        break;
                    }
                }

                if (found) {
                    current++;
                    count++;
                } else {
                    break;
                }
            }

            if (count > maxLength) {
                maxLength = count;
                start = arr[i];
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = start; i < start + maxLength; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\nLength: " + maxLength);
    }
}