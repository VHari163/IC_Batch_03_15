package Task3;

public class Bruteforce {
    public static void main(String[] args) {
        
        int [] salary ={45000, 65000, 35000, 90000, 65000, 80000};
        //O(1)

        //bubble sort
        for (int i = 0; i < salary.length - 1; i++) {
            for (int j = 0; j < salary.length - 1 - i; j++) {
                if(salary[j] > salary[j+1]){
                    int temp = salary[j]; 
                    salary[j] = salary[j+1];
                    salary[j+1] =temp;
                }
            }//O(n^2)
        }
        int highest = salary[salary.length-1];
        for (int i = salary.length-2; i > 0; i--) {
            if(salary[i] != highest){
                System.out.println("Second Highest : "+salary[i]);
                break;
            }
        }//O(n)
    }
}
