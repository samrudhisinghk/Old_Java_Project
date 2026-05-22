/**
 Program for sorting an array using both methods
 */
import java.util.Scanner;
public class sorting
{
    static int a[]=new int [10];
    static Scanner sc=new Scanner(System.in);
    public static void main(String args[])
    {
       
        sorting s=new sorting();
        System.out.println("Enter your choice\nS Selection sort or B Bubble sort");
        char ch=sc.next().charAt(0);
        System.out.println("Enter your 10 elements");
        
         for (int i=0; i<10;i++)
          a[i]=sc.nextInt();
        switch (ch)
        {
            case 'S':
            s.select();
            break;
            case 'B':
            s.bub();
            break;
            default:
            System.out.println("Invalid Input");
         }
      
    }
    public void select()
    {
       
        for (int i=0; i<9;i++)
        {
             for (int j=i+1; j<10;j++)
            {
                if (a[i]>a[j])
                {
                    int temp=a[j];
                    a[j]=a[i];
                    a[i]=temp;
                }
            }
            
        }
        
        for (int i=0; i<10;i++)
         System.out.println(a[i]);
    }
    public void bub()
    {
      
        for (int i=0; i<10;i++)
        {
             for (int j=0; j<9-i;j++)
            {
                if (a[j]>a[j+1])
                {
                    int temp=a[j];
                    a[j]=a[i];
                    a[i]=temp;
                }
            }
            
        }
        
       for (int i=0; i<10;i++)
         System.out.println(a[i]);
    }
}