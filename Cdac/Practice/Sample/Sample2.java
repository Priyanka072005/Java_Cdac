class Employee{
    private String name;
    private int empId;
    private double salary;

    public Employee(String name,int empId,double salary){
        this.name = name;
        this.empId = empId;
        this.salary = salary;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setEmpId(int empId){
        this.empId = empId;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }

    public String getName(){
        return name;
    }
    public int getEmpId(){
        return empId;
    }
    public double getSalary(){
        return salary;
    }

    public boolean equals(Employee obj){
        if(!(obj instanceof Employee)){
            return false;
        }
        Employee other = (Employee) obj;
        if(this.empId == other.empId)
            return true;
        return false;
    }


}
public class Sample2{
    public static void main(String[] args){
        Employee emp1 = new Employee("rohan",1,2000.0);
        Employee emp2 = new Employee("raman",10,2400.0);

        boolean flag = emp1.equals(emp2);
        System.out.println(flag);
    }
}