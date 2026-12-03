import java.util.Scanner;

public class MultiplicationTable
{
    public static void main(String[]s)
    {
        System.out.println("enter the no u want to print the multiplication table");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for ( int i=1;i<=10;i++)
       {
           System.out.println(num*i);

       }

    }
}
