package array_revise;

import java.util.Scanner;
// divide and con cover
//Binary search:
// Array must be in sorted form
public class binary_search
{
    public static void main(String[] args)
    {
        Scanner obj= new Scanner(System.in);
      int arr[]={11, 22, 33 ,44 ,55 ,66, 77};
      //          0   1   2   3  4   5   6
        int beg = 0, end = arr.length-1, mid = (beg+end)/2;
        System.out.println("Enter item to be searched:");
        int item = obj.nextInt();
        int c=0;
       // {11, 22, 33 ,44 ,55 ,66, 77};
        //  0   1   2   3  4   5   6
        // b=0 , e= 6 , mid =3
        //   4      6        5
        //    6      6       6
        while( beg<= end)
        {
            if( item == arr[mid])
            {
                c++;
                System.out.println("Item found at location :"+mid);
                break;
            }
            if(item > arr[mid])
            {
               beg= mid+1;
            }
            else
            {
                end = mid - 1;
            }
            mid = (beg + end)/2;
        }
       // if(beg>end)
        if( c== 0)
        {
            System.out.println("Item not found!");
        }

    }
}
