//Printing no.s from 1 to 10 using recursion
public class ProgR1
{
   public static void main(String args [])
   {
       ProgR1 obj=new ProgR1();
       int x=1;
       obj.recur(x);
   }
   
   public void recur(int n)
   {
       if (n==11)
       System.exit(0);
       else
       {
       System.out.println(n);
       recur(n+1);
    }
    }
}
