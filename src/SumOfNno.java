void main()
{
    IO.println("enter the value of n");
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int sum =0;
    for ( int i = 1;i<=num;i++)
    {

        sum = sum + i;

    }
    System.out.println("sum of first "+num+" natural no. is "+sum);
}