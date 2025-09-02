package array2;

import java.util.Scanner;

public class linear_search
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        int arr[]={11, 22, 33 , 44, 55 };
        System.out.println("Enter the element to be searched :");
        int item = obj.nextInt();
        int i;
        for(i=0;i< arr.length;i++)
        {
            if(item == arr[i])
            {
                System.out.println("Item found at !! " +i);
                break;
            }
        }
        if(i == arr.length)
        {
            System.out.println("item not  found !");
        }
    }
}
