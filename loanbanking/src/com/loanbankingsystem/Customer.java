package com.loanbankingsystem;

//Achieved Encapsulation 
public class Customer {

	private String name;
	private int age;
	private double salary;
	private int cibilScore;
	private Address address; // Has-A-Relation Achieved

	// Getters
	public String getName()
	{
		return name;
	}
	
	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	public int getCibilScore() {
		return cibilScore;
	}
	
	public Address getAddress() {
		return address;
	}

	// Setters
	public void setName(String name)
	{
		this.name=name;
	}
	
	public void setAge(int age) {
		this.age = age;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void setCibilScore(int cibilScore) {
		this.cibilScore = cibilScore;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

}
