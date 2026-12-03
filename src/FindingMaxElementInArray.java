public class FindingMaxElementInArray {
    public static void main(String[]s)
    {

       /* int array[]={1,23,45,67,46,25,87,68,46,57,88,78,88,95};
        int max=array[0];
        for (int i= 0;i< array.length;i++)
        {
            if (array[i]>max)
            {
                max=array[i];
            }

        }
        System.out.println("the max element of the array is: "+max);
    }*/
        int array[]={1,23,45,67,46,25,87,68,46,57,88,78,88,95};
        int max1=array[0],max2=array[0];
        for (int i= 0;i< array.length;i++)
        {
            if (array[i]>max1)
            {
                max2=max1;
                max1=array[i];

            }

        }
        System.out.println("the max element of the array is: "+max1);
        System.out.println("the second max element of the array is: "+max2);
    }
}
