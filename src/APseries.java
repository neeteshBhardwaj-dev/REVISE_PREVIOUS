void main()
{
    System.out.println("AP series contains three basic values which are a , n , d that results to find an");
    System.out.println("\n");
    System.out.println("enter the value of a");
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    System.out.println("enter the value of n");
    int n = sc.nextInt();
    System.out.println("enter the value of d");
    int d = sc.nextInt();
    System.out.print("the AP series is as Follows:");
    while ( n>0)
    {
        System.out.print(a+", ");
        a = a+d;
        n--;
    }
}