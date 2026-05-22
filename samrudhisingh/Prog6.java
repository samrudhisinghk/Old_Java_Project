//Program to find the sum of all the boundary elements of dda
import java.util.Scanner;
public class Prog6
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a[][]= new int [3][3];
        int sum=0;
        System.out.println("Enter 9 elements");
        for (int i=0;i<3;i++)
        {
            for (int j=0;j<3;j++)
            {
                a[i][j]=sc.nextInt();//
            }
        }
        System.out.println("Hello");
        int k=0;
        while(k<3)
        {
            sum+=a[0][k]+a[2][k];
            k++;
        }
        System.out.println(sum);
        int l=0;
        while(l<3)//if a bigger matrix is usd then use the required range of l
        {
            if (l==1)
            {
            
                sum+=a[l][0]+a[l][2];

            } 
            l++;
        }
        System.out.println(sum);
        System.out.println("the sum of the boundary elememts ");
    }
}