package Array_2d;

import java.util.Scanner;

//1 1 1 1 1          output:    1 1 1 1 1
//1 1 1 1 1                     1       1
//1 1 1 1 1                     1       1
//1 1 1 1 1                     1 1 1 1 1
public class hollowSquare_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = sc.nextInt();
        char hollowSquare[][]=new char[size][size];
        int i,j;
        for(i=0;i<size;i++)
        {
            for(j=0;j<size;j++)
            {
                if(i==0||i==size-1||j==0||j==size-1)
                {
                    hollowSquare[i][j]='*';
                }
            }
        }
        for(i=0;i<size;i++)
        {
            for(j=0;j<size;j++)
            {
                System.out.print(hollowSquare[i][j]+" ");
            }
            System.out.println();
        }
    }
}
