package Task4;

public class Bruteforce {
    public static void main(String[] args) {
        int [] products = {0, 15, 0, 25, 40, 0, 10};

        int [] second = new int[products.length];
        int count = 0;
        for (int i = 0; i < second.length; i++) {
            if(products[i] != 0){
                second[count] = products[i];
                count++;
            }
        }//O(n)
        System.out.println("array numbers : ");
        for (int i = 0; i < second.length; i++) {
            System.out.print(second[i]+" ");
        }//O(n)
    }
}
