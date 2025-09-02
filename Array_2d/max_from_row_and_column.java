package Array_2d;

import java.util.Scanner;

public class max_from_row_and_column {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and column:");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int arr[][] = new int[r][c];
        System.out.println("enter elements:");
        int i, j, sum = 0;
        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("elements are:");
        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        for (int k = 0; k < r; k++) {
            System.out.println("Max row:" + max(arr[k]));
        }
//        for(i=0;i<r;i++)
//        {
//            for (j = 0; j <c; j++)
//            {
//                int max = arr[0][0];
//                if (max < arr[j][i])
//                {
//                   // System.out.println( arr[j][i]);
//                }
//            }
//        }

        largestInColumn(3, arr);
    }

    public static int max(int[] arr) {
        int min = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static void largestInColumn(int cols, int[][] arr) {

        for (int i = 0; i < cols; i++) {
            int maxm = Integer.MIN_VALUE;
            // Initialize max to 0 at beginning
            // of finding max element of each column
            for (int j = 0; j < arr.length; j++)
                if (arr[j][i] > maxm)
                    maxm = arr[j][i];

            System.out.println(maxm);
        }
    }
}
