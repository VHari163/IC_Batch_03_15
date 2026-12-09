import java.util.Arrays;
import java.util.Scanner;

public class t1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //1.
        System.out.println("Enter size : ");
        int n2 = sc.nextInt();
        int [] arr = new int[n2];
        for(int i = 0;i<n2;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0;i<n2;i++){
            System.out.println(arr[i]);
        }
        //O(n)

        //2.
        System.out.println("Enter size : ");
        int n1 = sc.nextInt();
        int [] arr1 = new int[n1];
        for(int i = 0;i<n1;i++){
            arr1[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i = 0;i<n1;i++){
            sum += arr1[i];
        }
        System.out.println("Sum : "+sum);
        //O(n)

        //3.
        System.out.println("Enter size : ");
        int n3 = sc.nextInt();
        int [] arr3 = new int[n3];
        for(int i = 0;i<n3;i++){
            arr3[i] = sc.nextInt();
        }
        int sum1 = 0;
        for(int i = 0;i<n3;i++){
            sum1 += arr3[i];
        }
        System.out.println("Sum : "+sum1);
        double avg = (double)sum1/n3;
        System.out.println("Average : "+avg);
        //O(n)

        //4.
        System.out.println("Enter size : ");
        int n4 = sc.nextInt();
        int [] arr4= new int[n4];
        for(int i = 0;i<n4;i++){
            arr4[i] = sc.nextInt();
        }
        int even = 0;
        int odd = 0;
        for(int i = 0;i<n4;i++){
            if(arr4[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Even : "+even+"\n odd : "+odd);
        //O(n)

        //5.
        System.out.println("Enter size : ");
        int n9 = sc.nextInt();
        int [] arr9 = new int[n9];
        for(int i = 0;i<n9;i++){
            arr9[i] = sc.nextInt();
        }
        int largest = arr9[0];
        for(int i = 0;i<n9;i++){
            if(arr9[i] > largest){
                largest = arr9[i];
            }
        }
        System.out.println("Largest : "+largest);
        //O(n)

        //6.
        System.out.println("Enter size : ");
        int n8 = sc.nextInt();
        int [] arr8 = new int[n8];
        for(int i = 0;i<n8;i++){
            arr8[i] = sc.nextInt();
        }
        int smallest = arr8[0];
        for(int i = 0;i<n8;i++){
            if(arr8[i] < smallest){
                smallest = arr8[i];
            }
        }
        System.out.println("Smallest : "+smallest);
        //O(n)

        //7.
        System.out.println("Enter size : ");
        int n7 = sc.nextInt();
        int [] arr7 = new int[n7];
        for(int i = 0;i<n7;i++){
            arr7[i] = sc.nextInt();
        }
        boolean got = false;
        System.out.print("Enter teh Target Element : ");
        int target = sc.nextInt();
        for(int i = 0;i<n7;i++){
            if(arr7[i] == target){
                got = true;
                break;
            }
        }
        if(got){
            System.out.println("Found...!");
        }else{
            System.out.println("Not Found..!");
        }
        //O(n)

        //8.
        System.out.println("Enter size : ");
        int n6 = sc.nextInt();
        int [] arr6 = new int[n6];
        for(int i = 0;i<n6;i++){
            arr6[i] = sc.nextInt();
        }
        int coutnzero = 0;
        int countpos = 0;
        int coutnneg = 0;
        for(int i = 0;i<n6;i++){
            if(arr6[i] == 0){
                coutnzero++;
            }else if (arr6[i] > 0) {
                countpos++;
            } else {
                coutnneg++;
            }
        }
        System.out.println("Total = "+arr6.length+"\nPositive : "+countpos+"\ncNegative : "+coutnneg+"\nZero : "+coutnzero);
        //O(n)

        //9.
        System.out.println("Enter size : ");
        int n5 = sc.nextInt();
        int [] arr5 = new int[n5];
        for(int i = 0;i<n5;i++){
            arr5[i] = sc.nextInt();
        }
        for(int i =arr5.length-1;i>=0;i--){
            System.out.println(arr5[i]);
        }
        //O(n)

        //10.
        int[] copy = Arrays.copyOf(arr5, arr5.length);
        for(int i =0;i<copy.length;i++){
            System.out.println(copy[i]);
        }
        //O(n)

    }
}
