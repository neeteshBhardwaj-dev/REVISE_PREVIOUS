void main() {
   /* for ( int i =0 ; i< 9; i++)
    {
        for (int j = 0; j <= i; j++) {
            System.out.print("*");
        }
        System.out.println(" ");
    }*/

    /*for ( int i =0 ; i<=9; i++)
    {
        for (int j = 0; j <= 9-i; j++) {
            System.out.print("*");
        }
        System.out.println(" ");
    }*/
   /* Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();*/
   /* for ( int i =0 ; i<=n; i++)
    {
        for (int j = 0; j <= n; j++) {
            if (i+j>=n )
            {
                System.out.print("*");
            }
            else
            {
                System.out.print(" ");
            }
        }
        System.out.println(" ");
    }*/

    for (int i = 0; i <= 9; i++) {
        for (int j = 0; j <= 9 - i; j++) {
            if (i + j < 10/ 2) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
            System.out.println(" ");
        }

    }
}