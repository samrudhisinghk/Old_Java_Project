//sum of left and right diagonals separately
import java.util.Scanner;
public class Prog2
{
  public static void main(String args[])
  {
     Scanner sc= new Scanner (System.in);
     int a[][]=new int[2][2];
     System.out.println("enter 4 elements");
     int suml=0;
     int sumr=0;
     for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2;i2++)
         {
             a[i][i2]=sc.nextInt();
          }
     }
    
      for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2;i2++)
         {
             System.out.print(a[i][i2]+" ");
          }
          System.out.println();
     }
     int j1=0,j2=1;
     for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2&&j1<2;i2++)
         {
             if (i==i2)
             suml+=a[i][i2];
             
             sumr+=a[j1][j2];
             j1++;
             j2--;
          }
     }
     
     
     System.out.println("The sum of the right diagonal is "+sumr+" and the left is "+suml);
     
    }
}
