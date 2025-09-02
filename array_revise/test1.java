package array_revise;

import java.util.Scanner;
//  util package and scanner class..... both are pre defined and predefined package contains pre defined classes
// package contain classes
//import java.util.*;   star is used for all classes we don't need to write all the classes star ka use karke sare classes use ki ja sati hai
// iska disadvantage yeh hai ki sari classes load kar deta hai
public class test1
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the size:");
        int size = obj.nextInt();
        int arr[] = new int[size];
        //array size is fix we can't make changes during execution of program....wastage of memory agr elements kam hue
        // array of java is dynamic in nature
        System.out.println("Enter the elements");
        int i , c=0 ;//(flag)
        for(i=0;i<arr.length;i++)
        {
            arr[i]= obj.nextInt();
        }
        System.out.println("Enter the item which you  want to search :");
        int item = obj.nextInt();
        for(i=0;i< arr.length;i++)
        {
            if(item == arr[i])
            {
                System.out.println("Item found :"+i);
                break;  // loop todne ke liye
            }//not found  do not come during loop
        }
        //if(i == arr.length)
        if(c==0)
        {
            System.out.println("Item not found!");
        }
    }
}
