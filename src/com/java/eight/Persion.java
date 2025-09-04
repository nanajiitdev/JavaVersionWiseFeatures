package com.java.eight;

public class Persion {
	private int id;
	private String name;
	private String gender;
	private String phnumber;

	
	
	public Persion(int id, String name, String gender, String phnumber) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.phnumber = phnumber;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPhnumber() {
		return phnumber;
	}
	public void setPhnumber(String phnumber) {
		this.phnumber = phnumber;
	}
	

}
