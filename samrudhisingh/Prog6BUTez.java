//Program to find the sum of all the boundary elements of dda
import java.util.Scanner;
public class Prog6BUTez
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a[][]= new int [3][3];
        int sum=0;
        System.out.println("Enter 9 elements");
        for (int i=0;i<3;i++)
        {
            for (int j=0;j<3;j++)//i==1//j==0
            {
                a[i][j]=sc.nextInt();
                if ((i==0)||(i==2)||(j==0)||(j==2))
                sum+=a[i][j];
            }
        }
        
        System.out.println("the sum of the boundary elememts "+sum);
    }
}