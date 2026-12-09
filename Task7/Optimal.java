package Task7;

public class Optimal {
    public static void main(String[] args) {
        int [] arr = {2, 2, 1, 2, 3, 2, 2};
        int majority = arr[0];
        int count = 1;
        for (int i = 0; i < arr.length; i++) {
            if(count == 0){
                count++;
                majority = arr[i];
            }else if(majority == arr[i]){
                count++;
            }else{
                count--;
            }
        }
        System.out.println("Majority : "+majority);
        System.out.println("Count : "+count);
    }   
}
