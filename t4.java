import java.util.Scanner;

public class t4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        //1.
        System.out.println("Enter the Size of row:");
        int r1 = sc.nextInt();
        System.out.println("Enter the Size of column:");
        int c1 = sc.nextInt();
        int [][]rev1 = new int[r1][c1];
        int [][]rev2 = new int[r1][c1];
        System.out.println("First Matrix...!");
        for(int i = 0; i<rev1.length;i++){
            for (int j = 0; j < rev1[i].length; j++) {
                rev1[i][j] = sc.nextInt(); 
            }
        }  
        System.out.println("Second matrix...!");
        for(int i = 0; i<rev2.length;i++){
            for (int j = 0; j < rev2[i].length; j++) {
                rev2[i][j] = sc.nextInt(); 
            }
        }
        System.out.println("Addition of two matrices :");
        for(int i = 0; i<rev1.length;i++){
            for (int j = 0; j < rev1[i].length; j++) {
                System.out.print(rev1[i][j]+rev2[i][j]+" "); 
            }
            System.out.println();
        }//O(n^2)

        //2.
        System.out.println("Enter the Size of row:");
        int r2 = sc.nextInt();
        System.out.println("Enter the Size of column:");
        int c2 = sc.nextInt();
        int[][] mat2 = new int[r2][c2];

        System.out.println("Enter Matrix elements...!");
        for (int i = 0; i < mat2.length; i++) {
            for (int j = 0; j < mat2[i].length; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }

        int[][] trans = new int[c2][r2];
        for (int i = 0; i < mat2.length; i++) {
            for (int j = 0; j < mat2[i].length; j++) {
                trans[j][i] = mat2[i][j];
            }
        }

        System.out.println("Transpose of the matrix :");
        for (int i = 0; i < trans.length; i++) {
            for (int j = 0; j < trans[i].length; j++) {
                System.out.print(trans[i][j] + " ");
            }
            System.out.println();
        }

        //3.
        System.out.println("Enter the Size of square matrix (n):");
        int n3 = sc.nextInt();
        int[][] mat3 = new int[n3][n3];

        System.out.println("Enter Matrix elements...!");
        for (int i = 0; i < mat3.length; i++) {
            for (int j = 0; j < mat3[i].length; j++) {
                mat3[i][j] = sc.nextInt();
            }
        }

        int diagSum = 0;
        for (int i = 0; i < mat3.length; i++) {
            diagSum += mat3[i][i];
        }

        System.out.println("Sum of primary diagonal elements : " + diagSum);
    
        //4.
        System.out.println("Enter the Size of row:");
        int r4 = sc.nextInt();
        System.out.println("Enter the Size of column:");
        int c4 = sc.nextInt();
        int[][] mat4 = new int[r4][c4];

        System.out.println("Enter Matrix elements...!");
        for (int i = 0; i < mat4.length; i++) {
            for (int j = 0; j < mat4[i].length; j++) {
                mat4[i][j] = sc.nextInt();
            }
        }

        int maxSum = Integer.MIN_VALUE;
        int maxRow = -1;

        for (int i = 0; i < mat4.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < mat4[i].length; j++) {
                rowSum += mat4[i][j];
            }
            if (rowSum > maxSum) {
                maxSum = rowSum;
                maxRow = i;
            }
        }

        System.out.println("Row with maximum sum : Row index " + maxRow + " (Sum = " + maxSum + ")");
    
        //5.
        System.out.println("Enter the Size of row:");
        int r5 = sc.nextInt();
        System.out.println("Enter the Size of column:");
        int c5 = sc.nextInt();
        int[][] mat5 = new int[r5][c5];

        System.out.println("Enter Matrix elements...!");
        for (int i = 0; i < mat5.length; i++) {
            for (int j = 0; j < mat5[i].length; j++) {
                mat5[i][j] = sc.nextInt();
            }
        }

        System.out.println("Boundary elements of the matrix :");
        for (int i = 0; i < mat5.length; i++) {
            for (int j = 0; j < mat5[i].length; j++) {
                if (i == 0 || i == mat5.length - 1 || j == 0 || j == mat5[i].length - 1) {
                    System.out.print(mat5[i][j] + "  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}
