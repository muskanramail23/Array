package array2;

import java.util.Scanner;

public class  Array_sum
{
    public static void main(String[] args)
    {
     Scanner obj = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = obj.nextInt();
        int arr[]= new int[size];
        System.out.println("Enter the elements : ");
        int i, sum= 0;
        for(i=0;i< arr.length;i++)
        {
            arr[i]= obj.nextInt();
            sum = sum +arr[i];
        }
        System.out.println("Sum = "+  sum);
    }
}
