import java.util.Scanner;

public class FindWebType {
    public static void main(String[]s)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the full website url");
        String website = sc.nextLine();
        String webname = website.substring(website.lastIndexOf(".")+1,website.length());
        System.out.println(webname);
        if ( webname.equals("com"))
        {
          System.out.println("it is a commercial website");
        }
        else if ( website.equals("in"))
        {
          System.out.println("it is an indian government website");
        }
        else System.out.println("wrong entry");
    }
}
