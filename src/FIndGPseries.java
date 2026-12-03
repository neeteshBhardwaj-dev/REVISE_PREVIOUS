void main()
{
    System.out.println("Gp series s somehow similar to the AP series but requires a simple multiplication factor");
    System.out.println("enter the value of a");
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    System.out.println("enter the value of n");
    int n = sc.nextInt();
    System.out.println("enter the value of r");
    int r = sc.nextInt();
    System.out.print("the GP series is provided as follows: ");
    while(n>0)
    {
        System.out.print(a+", ");
        a=a*r;
        n--;
    }
}