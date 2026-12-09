package Task3;

public class Optimal {
    public static void main(String[] args) {
        
        int [] salary ={45000, 65000, 35000, 90000, 65000, 80000};

        int highest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < salary.length; i++) {
            if( highest > salary[i]){
                highest = salary[i];
                second = highest;
            }else if(second > salary[i] && salary[i] < highest){
                second = salary[i];
            }
        }  //O(n)

        if(second == Integer.MIN_VALUE){
            System.out.println("No second highest salary ...!");
        }else{
            System.out.println("Second Highest : "+second);
        }
    }
}
