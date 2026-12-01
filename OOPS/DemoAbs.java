package com.abstractin;
abstract class Employee{
	int empid;
	String empName;
	int empSal;
	
	public Employee(int empid , String empName , int empSal) {
		this.empid = empid;
		this.empName = empName;
		this.empSal = empSal;
	}
	public void display() 
	{
		System.out.println("EmployeeId: "+empid);
		System.out.println("EmployeeName: "+empName);
		System.out.println("Employee Salary: "+empSal);
	}
	public abstract void work();
}
class Developer extends Employee{
	
	public Developer(int empid , String empName , int empSal) {
		super(empid,empName,empSal);
	}

	@Override
	public void work() {
		System.out.println("Developer is coding ");
		
	}
	
}
class Trainer extends Employee{
	
	public Trainer(int empid , String empName , int empSal) {
		super(empid,empName,empSal);
	}

	@Override
	public void work() {
		System.out.println("Should train the developers");
		
	}
	
}
class Manager extends Employee{
	
	public Manager(int empid , String empName , int empSal) {
		super(empid,empName,empSal);
	}
	@Override
	public void work() {
		System.out.println("Manages the Employee ");
		
	}
	
}

public class DemoAbs {
	public static void main(String[] args) {
		
		Employee emp1 = new Developer(101,"davi",10000);
		Employee emp2 = new Trainer(102,"abhi",20000);
		Employee emp3 = new Manager(102,"jagan",30000);
		
		System.out.println("=====Developer=====");
		emp1.display();
		emp1.work();
		System.out.println("=====Trainer=======");
		emp2.display();
		emp2.work();
		System.out.println("======Manager=======");
		emp3.display();
		emp3.work();
	}
}

