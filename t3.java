import java.util.Scanner;

public class t3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        //1.
        System.out.println("Enter the Size :");
        int s8 = sc.nextInt();
        int []rev = new int[s8];
        for(int i = 0; i<rev.length;i++){
            rev[i] = sc.nextInt();
        }
        int temp = rev[0];
        for (int i = 0; i < rev.length-1; i++) {
           rev[i] = rev[i+1] ;
        }
        rev[rev.length-1] = temp;
        for (int i = 0; i < rev.length; i++) {
            System.out.println(rev[i]);
        }//O(n)

        //2.
        System.out.println("Enter the Size :");
        int rt = sc.nextInt();
        int []rrev = new int[rt];
        for(int i = 0; i<rrev.length;i++){
            rrev[i] = sc.nextInt();
        }
        System.out.println("Enter the no.of rotations : ");
        int k = sc.nextInt();
        while(k>0){
            int tem = rrev[rrev.length-1];
            for (int i = rrev.length-1; i >= 0 ; i--) {
                rrev[i] = rrev[i-1] ;
            }
            k--;
            rrev[0] = tem;
        }

        for (int i = 0; i < rrev.length; i++) {
            System.out.println(rrev[i]);
        }//O(n.k)

        //3.
        System.out.println("Enter the Size :");
        int eo = sc.nextInt();
        int []ev = new int[eo];
        for(int i = 0; i<ev.length;i++){
            ev[i] = sc.nextInt();
        }

        int left = 0;
        int right = ev.length - 1;
        while (left < right) {
            // Move left forward while element is already even
            while (left < right && ev[left] % 2 == 0) {
                left++;
            }
            // Move right backward while element is already odd
            while (left < right && ev[right] % 2 != 0) {
                right--;
            }
            // Swap an odd element on the left with an even element on the right
            if (left < right) {
                int tem = ev[left];
                ev[left] = ev[right];
                ev[right] = tem;
                left++;
                right--;
            }
        }
        for (int i = 0; i < ev.length; i++) {
            System.out.print(ev[i]);
        }//O(n)

        //4.
        System.out.println("Enter the Size :");
        int tr = sc.nextInt();
        int []tra = new int[tr];
        for(int i = 0; i<tra.length;i++){
            tra[i] = sc.nextInt();
        }
        System.out.println("Enter teh target number : ");
        int target = sc.nextInt();
        for (int i = 0; i < tra.length; i++) {
            for (int j = i+1; j < tra.length; j++) {
                if(tra[i]+tra[j] == target){
                    System.out.println(tra[i]+","+tra[j]);
                }
            }
        }//O(n^2)

        //5.
        System.out.println("Enter the Size :");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        if (arr.length < 2) {
            System.out.println("Not enough elements for a pair");
        } else {
            int minSoFar = arr[0];
            int maxDiff = arr[1] - arr[0];

            for (int i = 1; i < arr.length; i++) {
                int currentDiff = arr[i] - minSoFar;
                if (currentDiff > maxDiff) {
                    maxDiff = currentDiff;
                }
                if (arr[i] < minSoFar) {
                    minSoFar = arr[i];
                }
            }

            System.out.println("Maximum difference is : " + maxDiff);
        }



        
    }
}
