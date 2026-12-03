import java.util.Scanner;

public class FIndLeapyear
{
    public static void main(String[]s)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the year to find if leap or not");
        int year = sc.nextInt();
        if(year % 100 ==0)
        {
            if (year % 400 == 0)
                System.out.println("year is a leap year");
        }
        else if (year % 4 == 0)
        {
            System.out.println("year is a leap year");
        }
        else
        {
            System.out.println("wrong entry , again enter some good value year");
        }
    }
}
