import java.util.Arrays;
import java.util.Scanner;

public class t2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //11.
        System.out.println("Enter the Size :");
        int size = sc.nextInt();
        int []arr = new int[size];
        for(int i = 0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int firstlargest = arr[0];
        int secondlargest = arr[0];

        for(int i = 0; i<arr.length;i++){
            if(arr[i] > firstlargest){
                secondlargest = firstlargest;
                firstlargest = arr[i];
            }else if(arr[i] > secondlargest && arr[i] < firstlargest){
                secondlargest = arr[i];
            }
        }
        System.out.println("Second Largest : "+secondlargest);
        //O(n)

        //12.
        System.out.println("Enter the Size :");
        int len = sc.nextInt();
        int []arr1 = new int[len];
        for(int i = 0; i<arr1.length;i++){
            arr1[i] = sc.nextInt();
        }
        int firstsmallest = arr[0];
        int secsmallest = arr[0];

        for(int i = 0; i<arr1.length;i++){
            if(arr1[i] < secsmallest){
                if(arr1[i] < firstsmallest){
                    firstsmallest = secsmallest;
                    secsmallest = arr1[i];
                
                }else if (arr[i] > firstlargest){
                    secsmallest = arr1[i];
                }

            }
        }
        System.out.println("Second Smallest : "+secsmallest);
        //O(n)

        //13.
        System.out.println("Enter the Size :");
        int s = sc.nextInt();
        int []arr2 = new int[s];
        for(int i = 0; i<arr2.length;i++){
            arr2[i] = sc.nextInt();
        }
        System.out.println("Enter the number : ");
        int number  =  sc.nextInt();
        int count = 0;
        for(int i = 0; i< arr2.length;i++){
            if(arr2[i] == number){
                count++;
            }
        }
        System.out.println("Count of the given number is : "+count);
        //O(n)

        //14.
        System.out.println("Enter the Size :");
        int s1 = sc.nextInt();
        int []arr3 = new int[s1];
        for(int i = 0; i<arr3.length;i++){
            arr3[i] = sc.nextInt();
        }
        Arrays.sort(arr3);
        for (int i = 1; i < arr3.length; i++) {
            if (arr3[i] == arr[i - 1]) {
                if (i == 1 || arr3[i] != arr3[i - 2]) {
                    System.out.println(arr3[i]);
                }
            }
        }
        //O(nlogn)

        //15.
        System.out.println("Enter the Size :");
        int s2 = sc.nextInt();
        int []arr4 = new int[s2];
        for(int i = 0; i<arr4.length;i++){
            arr4[i] = sc.nextInt();
        }
        Arrays.sort(arr4);
        System.out.println(arr4[0]);
        for (int i = 1; i < arr4.length; i++) {
            if (arr4[i] == arr4[i - 1]) {
                continue;
            }else{System.out.println(arr4[i]);}
        }//O(n)


        //16.
        System.out.println("Enter the Size :");
        int s5 = sc.nextInt();
        int []arr5 = new int[s5];
        for(int i = 0; i<arr5.length;i++){
            arr5[i] = sc.nextInt();
        }
        int Count = 0;
        for(int i = 0;i<arr5.length;i++){
            if(arr5[i] != 0){
                arr5[Count] = arr5[i];
                Count++;
            }
        }
        for(int i = Count;i<arr5.length;i++){
            arr5[i] = 0;
        }
        for(int i = 0;i<arr5.length;i++){
            System.out.println(arr5[i]);
        }//O(n)

        //17.
        System.out.println("Enter the Size :");
        int s6 = sc.nextInt();
        int []arr6 = new int[s6];
        for(int i = 0; i<arr6.length;i++){
            arr6[i] = sc.nextInt();
        }
        int last = arr6.length-1;
        int first = 0;
        int temp;
        for(int i = first,j = last; i < j;j--,i++){
            temp = arr6[i];
            arr6[i] = arr6[j];
            arr6[j] = temp; 
        }
        for (int i = 0; i < arr6.length; i++) {
            System.out.println(arr6[i]);
        }//O(n)

        //18.
        System.out.println("Enter the Size :");
        int s7 = sc.nextInt();
        int []arr7 = new int[s7];
        for(int i = 0; i<arr7.length;i++){
            arr7[i] = sc.nextInt();
        }
        boolean sorted = true;
        for (int i = 0; i < arr7.length-1; i++) {
            if(arr7[i] > arr7[i+1]){
                sorted = false;
                break;
            }
        }
        if(sorted){
            System.out.println("Sorted .....!");
        }else{
            System.out.println("not sorted...!");
        }//O(n)

        //19.
        System.out.println("Enter the Size :");
        int s8 = sc.nextInt();
        int []arr8 = new int[s8];
        for(int i = 0; i<arr8.length;i++){
            arr8[i] = sc.nextInt();
        }
        int original = 0;
        int arrsum = 0;
        for (int i = 1; i <= arr8.length+1; i++) {
            original += i;
        }
        for (int i = 0; i < arr8.length; i++) {
            arrsum += arr8[i]; 
        }

        System.out.println("Missing number is : "+(original-arrsum));
        //O(n)

        //20.
        for (int i = 0; i < arr7.length; i++) {
            boolean alreadyPrinted = false;
            for (int p = 0; p < i; p++) {
                if (arr7[p] == arr7[i]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (alreadyPrinted) continue;

            for (int j = 0; j < arr8.length; j++) {
                if (arr7[i] == arr8[j]) {
                    System.out.println(arr7[i]);
                    break;
                }
            }
        }//O(mxn)

    }
}
