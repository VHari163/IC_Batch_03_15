package Task2;

import java.util.HashSet;

public class Optimal {
    public static void main(String[] args) {
        
        int arr[] = {10, 20, 35, 40, 50, 60};
        int target = 90;

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            int component = target - arr[i];
            if(!set.contains(component)){
                System.out.println(arr[i]+" + "+component+" = "+(arr[i]+component));
            }
           set.add(arr[i]); 
        }
    }
}
