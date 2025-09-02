package array;

import java.util.Scanner;

public class insert
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("enter the size :");
        int size = obj.nextInt();
        int arr[]=new int[size+1];
        System.out.println("Enter the elements :");
        int i;
        for(i=0;i<size;i++)
        {
            arr[i]=obj.nextInt();
        }
        System.out.println("Enter the element to insert :");
        int item =obj.nextInt();
        System.out.println("Enter the position :");
        int pos = obj.nextInt();
        // 11 22 33 44 55  -        item = 88 pos = 1
        // 0 1    2  3  4  5
        //dragging
        for(  i=size -1; i>= pos; i--)
        {
            arr[i+1]=arr[i];
        }
        arr[pos]=item;
        System.out.println("After insertion:");
        for(i=0;i< arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
