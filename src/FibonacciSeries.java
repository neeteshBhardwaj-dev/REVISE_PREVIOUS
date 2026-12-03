void main()
{
    //Fibonacci series is " the next number od digit is the sum of previous two digits
    int a = 0, b=1;
    Scanner sc= new Scanner(System.in);
    System.out.println("enter the no of repetitions: ");
    int n = sc.nextInt();
    System.out.print("the fibonacci series is provided as follows: ");
    System.out.print(a+", "+b+", ");
    while ( n> 0)
    {
        int c= a+b;
        a=b;
        b=c;

        n--;
        System.out.print(c+", ");

    }
}