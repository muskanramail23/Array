package array2;

import java.util.Scanner;

public class Array_max
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
     //int arr[]={5,3,9,11,7};
     //int max= arr[0],i;
     //int min=arr[0];
     //   int i , max=0 ,min = 0;
        System.out.println("Enter size :");
        int size = obj.nextInt();
        int arr[]= new int[size];
        int i , max=arr[0],min= arr[0];
        System.out.println("Enter elements : ");
        for(i=0;i<size;i++)
        {
            arr[i]= obj.nextInt();
        }
     for(i=1; i< arr.length;i++)
     {
         if(arr[i]>max)
         {
             max=arr[i];
         }
         if(arr[i]<max)
         {
             min = arr[i];
         }
     }
        System.out.println("Max: "+max);
        System.out.println("Min: "+min);
    }
}
