package Array_2d;

public class Array_rotation
{
    public static void main(String[] args)
    {

        int[][] arr = {{1,2,3},
                {4,5,6},
                {7,8,9}};
        System.out.println("GIVEN ARRAY");
        for (int i = 0; i < arr.length; i++)
        {
            for(int j = 0 ; j<arr[0].length ;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        //TRANSPOSE

        for (int i = 0; i < arr.length; i++)
        {
            for(int j = i ; j<arr[0].length ;j++)
            {
                int a = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = a;
            }
        }

        for (int i = 0 ; i< arr.length ; i++){
            rev(arr[i]);
        }
        System.out.println("ROTATED ARRAY");
        for (int i = 0; i < arr.length; i++)
        {
            for(int j = 0 ; j<arr[0].length ;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    private static void rev(int[] arr)
    {
        int p = 0;
        int q = arr.length-1;
        while(p<q){
            int a = arr[p];
            arr[p] = arr[q];
            arr[q] = a;
            p++;
            q--;

        }
    }
}
