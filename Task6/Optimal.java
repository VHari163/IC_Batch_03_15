package Task6;

public class Optimal {
   public static void main(String[] args) {
        int [] arr = {1, 2, 3, 5, 6, 7};

        int N = 7;
        long originalsum = N*(N+1)/2;
        long arrsum = 0 ;
        
        System.out.println("original sum = "+originalsum);
        for (int i = 0; i < arr.length; i++) {
            arrsum += arr[i];
        }
        System.out.println("Array SUm = "+arrsum);

        System.out.println("Missing Number : "+(originalsum-arrsum));
   } 
}
