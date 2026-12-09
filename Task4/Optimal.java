package Task4;

public class Optimal {
    public static void main(String[] args) {
        int [] products = {0, 15, 0, 25, 40, 0, 10};

        int count = 0;
        for( int i = 0; i < products.length; i++){
            if(products[i] != 0){
                int temp = products[count];
                products[count] = products[i];
                products[i] = temp;
                count++;
            }
        }//O(n)
        System.out.println("Array Elements : ");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }//O(n)

    }
}
