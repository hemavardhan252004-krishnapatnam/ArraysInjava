/*Demonstrate encapsulation using a class Employee with private fields and public getters/setters.*/
import java.util.*;
class Employee{
    private int id;
    private String name;
    private int salary;

    public void setid(int id){
        this.id=id;
    }
    public int returnid(){
        return id;
    }
    public void setname(String name){
        this.name=name;
    }
    public String returnname(){
        return name;
    }
    public void setSalary(int salary){
        this.salary=salary;
    }
    public int getSalary(){
        return salary;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Employee emp=new Employee();
        emp.setid(123);
        emp.setname("Hema vardhan");
        emp.setSalary(400000);
        System.out.println(emp.returnid());
        System.out.println(emp.returnname());
        System.out.println(emp.getSalary());
        sc.close();
    }
    
}
