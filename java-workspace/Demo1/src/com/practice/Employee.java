package com.practice;

public class Employee extends Person {
    protected int id;
    protected String department;
    protected double salary;
    protected MyDate dateOfJoin;

    public Employee(String name, int id, String department, double salary, MyDate dateOfBirth, MyDate dateOfJoin) {
        super(name, dateOfBirth); // constructor chaining
        this.id = id;
        this.department = department;
        this.salary = salary;
        this.dateOfJoin = dateOfJoin;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public MyDate getDateOfJoin() { return dateOfJoin; }
    public void setDateOfJoin(MyDate dateOfJoin) { this.dateOfJoin = dateOfJoin; }

    @Override
    public String toString() {
        return "Employee [" + super.toString() + ", id=" + id + ", department=" + department + ", salary=" + salary + ", dateOfJoin=" + dateOfJoin + "]";
    }

    @Override
    public void printDetails() {
        System.out.println(this.toString());
    }
}
