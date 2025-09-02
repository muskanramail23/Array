package array2;

import java.util.Scanner;

public class user_input
{
    public static void main(String[] args)
    {
     Scanner obj = new Scanner(System.in);
        System.out.println("Enter the integer : ");
        int num1 = obj.nextInt();
        System.out.println("Enter the second integer :");
        int num2 = obj.nextInt();
        System.out.println("Number : "+ num1 +" , "+num2);
    }
}
