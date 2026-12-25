import java.util.*;

abstract class Employee {
    private String name;
    private int id ;
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public int getId(){
        return id;
    }
    //polymorphism overridding method of toString method 
    //@override
    public String toString(){
        return "Employee Name :"+ name + " Employee Id :"+ id +" salary :"+ calculatesalary();
    }
    public abstract double calculatesalary();
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;
    public FullTimeEmployee(String name , int id,double monthlySalary){
        super(name,id);
        this.monthlySalary = monthlySalary;
    }
    public double calculatesalary(){
        return monthlySalary;
    }
}
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursworked;
    public PartTimeEmployee(String name , int id,double hourlyRate,int hoursworked){
        super(name,id);
        this.hourlyRate = hourlyRate;
        this.hoursworked = hoursworked;
    }
    public double calculatesalary(){
        return hourlyRate * hoursworked;
    }
}
//payroll system
class PayrollSystem {
    private List<Employee> emplist;
    public PayrollSystem() {
        emplist = new ArrayList<>();

    }
    public void addEmployee(Employee emp) {
        if(emp == null){
            System.out.println("Invalid employee data.");
            return;
        }else{
            emplist.add(emp);
        }
    }

    public void removeEmployee(int id){
        Employee emptoRemove = null;
        for(Employee emp : emplist){
            if(emp.getId() == id){
                emptoRemove = emp;break;
            }
        }
        if(emptoRemove != null) {
            emplist.remove(emptoRemove);

        }else{
            System.out.println("Employee with Id" + id + "not found.");
        }
    }
    public void displayPayroll(){
        for(Employee emp : emplist){
            System.out.println(emp.toString());
        }
    }

}
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        PayrollSystem payroll = new PayrollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("Vikas", 1, 50000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Rahul", 2, 200, 20);
        PartTimeEmployee emp3 = new PartTimeEmployee("Priya", 3, 150, 25);
        PartTimeEmployee emp4 = new PartTimeEmployee("Priyanka", 4, 150, 25);
        payroll.addEmployee(emp1);
        payroll.addEmployee(emp2);
        payroll.addEmployee(emp3);
        payroll.addEmployee(emp4);

        System.out.println("Initial Employee Details: \n");
        payroll.displayPayroll();
        System.out.println("Removing Employee with Id 1: \n");
        payroll.removeEmployee(1);
        System.out.println("Updated Employee Details: \n");
        payroll.displayPayroll();
        
    }
}