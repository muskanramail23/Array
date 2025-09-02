package array;
import java.util.Scanner;
public class delete
{
    public static void main(String[] args)
    {
      Scanner obj = new Scanner(System.in);
      int arr[] = {11, 22, 33, 44, 55};
        System.out.println("Enter the position = ");
        int pos = obj.nextInt();
        // 11 22 33 44 55    pos =1
        // 0   1  2  3   4
        //     i  i+1
        int i;
        for( i= pos;i< arr.length-1;i++)
        {
            arr[i]=arr[i+1];
        }
        System.out.println("After deletion : ");
        for(i=0;i< arr.length-1; i++)
        {
            System.out.println(arr[i]);
        }
    }
}
