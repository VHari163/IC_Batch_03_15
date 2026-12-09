package Task5;

public class Bruteforce {
    public static void main(String[] args) {
        int [] profits = {-5, 2, 3, -1, 4, -8, 6};

        int start = 0;
        int end = 0;
        int maxsum = Integer.MIN_VALUE;

        for (int i = 0; i < profits.length; i++) {
            int sum = 0;
            for (int j = 0; j < profits.length; j++) {
                sum += profits[i];
                if(maxsum > sum){
                    maxsum = sum;
                    start = i;
                    end = j;
                }
            }
        }
        System.out.println("Max Sub Array Profits : ");
        
        System.out.print("Subarray: [");
        for (int i = start; i <= end; i++) {
            System.out.print(profits[i]);

            if (i < end) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

    }
}
