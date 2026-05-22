//Matrix addition
import java.util.Scanner;
public class Prog3
{
  public static void main(String args[])
  {
     Scanner sc= new Scanner (System.in);
     int a[][]=new int[2][2];
     int b[][]=new int [2][2];
     System.out.println("enter 8 elements");
          int c[][]=new int [2][2];
     for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2;i2++)
         {
             a[i][i2]=sc.nextInt();
             b[i][i2]=sc.nextInt();
             c[i][i2]=a[i][i2]+b[i][i2];
          }
     }
      for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2;i2++)
         {
             System.out.print(c[i][i2]+" ");
          }
          System.out.println();
     }
     
     
    }
}