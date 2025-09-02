package array;

public class first
{     // use to store similar type of data elements
    public static void main(String[] args)
    {
      /*int a= 10; // a has 10 elements
      a = 90;
        System.out.println(a);*/
        int arr[]={11 ,22,33,44}; // identifier ,[] subscript
        // 0 1 2 3(4 size)
        //for(int i= 0; i< arr.length; i++)
        {
             for(int i= arr.length-1;i>=0;i--) //.... for reverse
                System.out.println(arr[i]);
        }
    }
}
