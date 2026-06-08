package com.collegeStaff;

public class LabStaff extends Staff{
	private double salary;
	
	public LabStaff(int id, String name,double salary)
	{
		super(id,name);
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) throws StaffException{
		if(salary<0) {
			throw new StaffException("salary",salary);
		}
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "LabStaff ["+super.toString() +"Salary : "+ salary + "]";
	}
	
}
