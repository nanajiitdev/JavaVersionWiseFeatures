package com.java.eight;

public class Employee {
	private int empid;
	private String empName;
	private int dept;
	private int salary;
	
	public Employee(int empid, String empName, int dept, int salary) {
		super();
		this.empid = empid;
		this.empName = empName;
		this.dept = dept;
		this.salary = salary;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getDept() {
		return dept;
	}
	public void setDept(int dept) {
		this.dept = dept;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	

}
