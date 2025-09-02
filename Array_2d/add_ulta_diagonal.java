package Array_2d;

import java.util.Scanner;

// array hamesha sqare form mai rehna chihye
public class add_ulta_diagonal
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the row and column:");
        int r = obj.nextInt();
        int c = obj.nextInt();
        if( r == c)
        {
            int arr[][]= new int[r][c];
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
            int sum =0;
            for(i=0;i<r;i++)
            {
                for(j=0;j<c;j++)
                {
                    if(i + j== r-1) //or c-1
                    {
                        sum = sum + arr[i][j];
                    }
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
            System.out.println("Sum : "+sum);
            System.out.println("square");
        }
        else
        {
            System.out.println("Not square");
        }
    }
}
