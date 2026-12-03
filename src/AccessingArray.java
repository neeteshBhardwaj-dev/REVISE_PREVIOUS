import java.util.Scanner;

public class AccessingArray {
    public static void main(String[]s)
    {
        // print array directly
        /*int a[]= {1,2,3,4 ,5,6,7,8,9};
        for (int i =0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }*/

        // enter array elements from user input
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []b = new int [n];
        for (int i =0;i<b.length;i++)
        {
            b[i] = sc.nextInt();
        }
        for (int i =0;i<b.length;i++)
        {
            System.out.println(b[i]);
        }
    }
}
