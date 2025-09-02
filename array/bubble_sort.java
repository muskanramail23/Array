package array;
// bubble sort: arranging elements in a particular order ascending or descending
public class bubble_sort
{
    public static void main(String[] args)
    {
       int arr[] = {8,4,7,3};
       int i,j;
       for( i= 0; i< arr.length-1;i++)// no. of steps
       {
          for( j= 0; j< arr.length-1;j++)  // comparison
          {
              if( arr[j] > arr[j+1]) // arr[j] > arr[j+1] for descending order
              {
                   int t= arr[j];
                   arr[j]=arr[j+1];
                   arr[j+1]=t;
              }
          }
       }
        System.out.println("After sorting");
        for(i=0;i< arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
}
