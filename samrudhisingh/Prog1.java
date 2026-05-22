//Highest and lowest element
import java.util.Scanner;
public class Prog1
{
  public static void main(String args[])
  {
     Scanner sc= new Scanner (System.in);
     int a[][]=new int[2][2];
     System.out.println("enter 4 elements");
     int max=0;
     int min=0;
     for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2;i2++)
         {
             a[i][i2]=sc.nextInt();
          }
     }
     min=a[0][0];
     for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2;i2++)
         {
             if(max<a[i][i2])
             max=a[i][i2];
             if(min>a[i][i2])
             min=a[i][i2];
          }
     }
     System.out.println("The highest is "+max+" and the lowest is "+min);
     
    }
}
