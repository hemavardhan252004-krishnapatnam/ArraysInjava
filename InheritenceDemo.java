/*Implement inheritance with classes Person → Employee. */
class person{
    int age;
    String name;

    person(int age,String name){
        this.age=age;
        this.name=name;
    }
    void display(){
        System.out.println("The name of the person is: "+name);
        System.out.println("The age of the person is: "+age);
    }
}
class Employee extends person{
    String employeeId;
    String Designation;

    Employee(String name,int age,String employeeId,String Designation){
        super(age, name);
        this.employeeId=employeeId;
        this.Designation=Designation;
    }
    void display(){
        super.display();
        System.out.println("The employeeId is: "+employeeId);
        System.out.println("The Designation is: "+Designation);
    }
}
public class InheritenceDemo{
    public static void main(String[] args) {
        Employee obj=new Employee("Hema vardhan", 21, "Emp12309879008", "Blockchaindeveloper,CyberSecurity Analyst");
        obj.display();
    }
    
}
