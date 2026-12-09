package Task1;

public class Bruteforce {
    public static void main(String[] args) {
        int [] arr = {10,20,30,40,50,60,70,70,40,30};

        for (int i = 0; i < arr.length; i++) {
            boolean duplicate = false;
            for (int j = 0; j < arr.length; j++) {
                if(arr[i] == arr[j]){
                    duplicate = true;
                    break;
                }
            }
            if(duplicate){
                System.out.println(arr[i]);
            }
        }

        //time complixity = O(n^2)
    }
}
