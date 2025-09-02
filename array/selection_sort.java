package array;

public class selection_sort
{
    public static void main(String[] args)
    {
        int arr []= {4 , 2 , 6 , 3 , 1 , 5};
        //          0   1   2   3   4   5
                  //i'
        //         min
                 //          j..................
        int i,j;
        for(i=0;i< arr.length;i++)
        {
            int min = i;
            for( j= i+1;j < arr.length;j++)
            {
             if(arr[j] < arr[min])
             {
                 min=j;
             }
            }
            if( i!= min)
            {
                int t = arr[i];
                arr[i]= arr[min];
                arr[min]=t;
            }
        }
        for(i=0; i< arr.length;i++)
        {
            System.out.println(arr[i] +" ");
        }
    }
}
