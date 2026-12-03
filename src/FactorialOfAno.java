void main()
{
   /* System.out.println("enter a no to find its factorial");
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int fact = 1;
    while(num>0)
    {
        fact =num*fact;
        num--;
    }
    System.out.println("the factorial for the given no is "+fact);*/


    // now using thr for loop
    Scanner sc = new Scanner(System.in);
    System.out.println("enter a no to find factorial");
    int num =sc.nextInt();
    int sum = 1;
    for (int i =num;i>=1;i--)
    {
        sum = sum*i;
    }
    System.out.println(sum);
}