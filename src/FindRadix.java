import java.util.Scanner;

public class FindRadix
{
    public static void main(String[]s)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any kind of number either numeric or alpha numeric");
        String num =sc.next();
        if (num.matches("[01]+"))
            System.out.println("the binary radix = 2");
        else if (num.matches("[0-7]+"))
            System.out.println("the octal radix = 8");
        else if ( num.matches("[0-9A-Za-z]+"))
            System.out.println("hexadecimal radix = 16");
        else System.out.println("decimal radix ");
    }
}
