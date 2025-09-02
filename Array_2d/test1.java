package Array_2d;

import java.util.Scanner;

public class test1
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the row and column:");
        int r = obj.nextInt();
        int c = obj.nextInt();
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
       for(i=0;i<r;i++)
       {
           for(j=0;j<c;j++)
           {
               System.out.print(arr[i][j]+" ");
           }
           System.out.println();
       }
    }
}
