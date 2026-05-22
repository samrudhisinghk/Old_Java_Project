//Program to test string buffer functions
public class ProgSB1
{
   public static void main(String args[])
   {
       StringBuffer obj= new StringBuffer("HELLO ");
       obj.append(" WORLD!");
       System.out.println(obj);
       obj.insert(6,"THERE");
       System.out.println(obj);
       System.out.println(obj.capacity());
       obj.setLength(20);
       System.out.println(obj.reverse());
       obj.setCharAt(15,'Q');
       System.out.println(obj);
       obj.delete(0,17);
      System.out.println(obj);
    }
}
