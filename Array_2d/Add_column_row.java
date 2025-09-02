package Array_2d;

import java.util.Scanner;

public class Add_column_row
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the row and column:");
        int r = obj.nextInt();
        int c = obj.nextInt();
        int arr[][]= new int[r][c];
       // int sum =0;
        System.out.println("Enter elements:");
        int i,j;
        for(i=0;i<r;i++)
        {
            for(j=0;j<c;j++)
            {
                arr[i][j]=obj.nextInt();
            }
        }
        System.out.println("Elements are:");
        for(i=0;i<r;i++)
        {
            for(j=0;j<c;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("row sum:");
        for(i=0;i<r;i++)
        {
            int sum =0;
            for(j=0;j<c;j++)
            {
                sum = arr[i][j] + sum;
            }
            System.out.println(sum);
        }
        System.out.println("column sum:");
        for(i=0;i<r;i++)
        {
            int sum =0;
            for(j=0;j<c;j++)
            {
                sum = sum + arr[j][i];
            }
            System.out.println(sum);
        }
    }
}
