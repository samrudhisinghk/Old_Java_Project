//Program to find the highest number that can be formed from a combination of digits of a number entered
import java.util.Scanner;
	public class HighestNumber 
	{
	   public void sort(int n, int q[], int le) 
	    {
	        for (int i = 0; i < le; i++) 
	        {
	            for (int j = 0; j < le-1-i; j++) 
	            {
	                if (q[j+1] > q[j]) 
	                {
	                    n = q[j+1];
	                    q[j+1] = q[j];
	                    q[j] = n;
	                }
	            }
	        }
	    }
	
	    public void display(int le, int q[]) 
	    {
	        
            int x=0;
	        for (int i = 0; i < le; i++) 
	        {
                x=x*10+q[i];
	        }
            System.out.println("Highest form: "+x);
	    }
	
	    public static void main(String args[]) 
	    {
	        Scanner in = new Scanner(System.in);
	        HighestNumber hn = new HighestNumber();
	        System.out.print("Enter a number:");
	         int num=in.nextInt();
            in.close();
	            if (num < 0)
	            {
	                System.out.println("Negative number entered\nAbsolute value considered");
                    num = (int) Math.abs(num);
	            }
	            String temp= Integer.toString(num);
              int  l=temp.length();
	          
	            int[] arr = new int[l];
            int n=num;
            int d=0;
            int le=l;
	            while (n != 0) 
	            {
	                d = n % 10;
	                n = n / 10;
	                arr[--l] = d;
	            }
            
	                hn.sort(num, arr, le);
	                hn.display(le, arr);
	       
	    }
	}