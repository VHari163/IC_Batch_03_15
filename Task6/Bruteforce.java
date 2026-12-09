package Task6;

public class Bruteforce {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 5, 6, 7};
        int n = 7;
        int i = 1;
        while (i <= n ) {

            boolean found = false;
            int j = 0;
            while( j < arr.length) {

                if (arr[j] == i) {
                    found = true;
                    break;
                }
                j++;
            }

            if (found == false) {
                System.out.println("Missing ID: " + i);
                break;
            }
            i++;
        }
    }
}