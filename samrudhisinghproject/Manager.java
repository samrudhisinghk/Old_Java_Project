//Program to understand inheritance
public class Manager extends Employee 
{
    public Manager(int salary) 
    {
        super(salary);
    }
    public void work() 
    {
        System.out.println("The manager is working");
    }
    public void addEmployee() {
        System.out.println("The manager is adding employees");
    }
    public static void main(String[] args) {
        Employee obj1 = new Employee(40000);
        Manager obj2 = new Manager(70000);
        obj1.work();
        System.out.println("Employee's salary: " + obj1.getSalary());
        obj2.work();
        System.out.println("Manager's salary: " + obj2.getSalary());
        obj2.addEmployee();
    }
}