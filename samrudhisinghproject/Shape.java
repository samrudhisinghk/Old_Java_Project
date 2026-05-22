public class Shape 
{
    double breadth;
    double length;
   Shape()
    {
        breadth=0.0;
        length=0.0;
    }
    public double getPerimeter() 
    {
        return 2*(length+breadth);
    }
   public double getArea() 
   {
        return length*breadth;
    }
}


