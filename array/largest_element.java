package array;

import java.util.Arrays;

public class largest_element
{
    public static void main(String[] args)
    {
        int arr[]={ 8, 8, 5, 9, 7, 2}; //to find maximum no duplicacy
        Arrays.sort(arr);
        System.out.println("max : " + arr[arr.length-1]);
        System.out.println(" 2max : "+ arr[arr.length-2]);
    }
}
