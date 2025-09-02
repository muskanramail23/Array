package array;

import java.util.Arrays;

public class frequency_of_elements
{
    public static void main(String[] args)
    {
        int arr[]= { 3 ,8 ,5, 3, 4 , 8 ,3 ,8 };
        //          3 3 3 4 5 8 8 8
        Arrays.sort(arr);
        System.out.println("After sorting :");
        int i , c=1 ;
        for(i=0; i< arr.length-1;i++)
        {
            if(arr[i] == arr[i+1] )
            {
                c++;
            }
            //System.out.print(arr[i] + " ");
            if(arr[i] != arr[i+1])
            {
                //if(c>1) // find duplicate
               // {
                    System.out.println(arr[i] + " : " + c);
                //}
                c=1;
            }
        }
       // if(c>1) {find duplicate
            System.out.println(arr[i] + " : " + c);
        //}
    }
}
