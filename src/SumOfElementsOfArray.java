import java.util.Scanner;

public class SumOfElementsOfArray {
    public static void main(String[]s)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
        int num = sc.nextInt();
        int array [] = new int[num];
        int sum = 0;
        for (int i = 0; i< array.length;i++)
        {
            array[i] = sc.nextInt();
            sum =sum+array[i];
        }
        System.out.println("the sum of all the elements of the array is: "+sum);

    }
}
