package array;
// find unigue*
// find duplicate.......   duplicate bss 2 bar ata hai
// remove duplicacy
//find the second-largest element
// frequency of each element in array
public class unique_element
{
    public static void main(String[] args)
    {
        int arr[]= { 3 , 8 ,5,  3, 4 , 8 , 3 , 8 };
        int i,j;
        for(i=0; i< arr.length;i++)
        {
            int c = 0;
            for( j=0; j< arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    c++;
                }
            }
            //if(c==1)
            if(c>1)
            {
                System.out.println(arr[i] + " : "+ c);
            }
        }
    }
}
