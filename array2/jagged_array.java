package array2;

import java.util.Scanner;

public class jagged_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
       int arr[][]= new int[3][];
       // System.out.println(arr.length); //rows count karega
       // System.out.println(arr[i].length);//column counting
        System.out.println("enter the column");
        int i,j;
        for(i=0;i< arr.length;i++)
        {
            arr[i]=new int[sc.nextInt()];
        }
        System.out.println("enter elements:");
        for(i=0;i< arr.length;i++)
        {
            for(j=0;j<arr[i].length;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("elements are:");
        for(i=0;i< arr.length;i++)
        {
            for(j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
