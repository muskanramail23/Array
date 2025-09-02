package array_revise;
// 1*(2+3+4+5)
//2*(1+3+4+5)
//3*(1+2+4+5)
//4*(1+2+3+5)
//5*(1+2+3+4)

// 11 22 33 44 55
// 22 11 44 33 55 ....swap the adjacent element
public class test2
{
    public static void main(String[] args)
    {
      int arr[]={1,2,3,4,5};
      int i,j ;
      for(i=0;i< arr.length;i++)
      {
         int sum =0;
         for(j=0;j< arr.length;j++)
         {
             //if(i!=j)

             sum = sum + arr[j];

         }
             sum = sum - arr[i];

             System.out.println(sum * arr[i]);
      }
    }
}
