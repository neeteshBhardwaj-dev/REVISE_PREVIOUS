import java.util.Scanner;

public class LearningMethods
{  // to find the maximum of the given numbers

   /* int max(int a ,int b)
    {
        if(a>b)
            return a;
        else
            return b;
    }*/

    // to check if the given no is prime or not


    /*boolean IsPrime(int n)
    {
        for(int i = 2;i<n/2;i++)
        {
            if(n%i ==0)
                return false;
        }
        return true;
    }*/

    int gcd(int m, int n)
    {
        while (m!=n)
        {
            if(m>n)
            {
                m=m-n;

            }
            else
            {
                n=n-m;
            }
        }
        return m;
    }
    public static void main(String[]s)
    {
        LearningMethods LMS = new LearningMethods();
        Scanner sc = new Scanner(System.in);
        /*System.out.print("enter the value of a ");
        int a = sc.nextInt();
        System.out.print("enter the value of b ");
        int b= sc.nextInt();
        System.out.println("--------------------------");
        System.out.println("the maximum element is "+LMS.max(a,b));*/
       /* int num = sc.nextInt();

       //finding if a no is prime or not


        LMS.IsPrime(num);
        if (LMS.IsPrime(num)==true)
        {
            System.out.println("the number you provided is a prime no.");
        }
        else
        {
            System.out.println("the number u provided is not a prime no.");
        }*/

        // to find the HCF of the given numbers

        System.out.println("enter the first number");
        int num1= sc.nextInt();
        System.out.println("enter the second number");
        int num2 = sc.nextInt();
        System.out.println("------------------------");
        System.out.println("the HCF of the numbers u provided is: "+LMS.gcd(num1,num2));


    }
}
