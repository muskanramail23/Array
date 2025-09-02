package array;

import java.util.Arrays;
import java.util.HashSet;

public class hash_set
{
    public static void main(String[] args)
    {
        Integer arr[]= { 3 ,8 ,5, 3, 4 , 8 ,3 ,8 };
        HashSet<Integer> obj= new HashSet<>(Arrays.asList(arr));
        System.out.println(obj);
    }
}
