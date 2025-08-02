package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Employee_Dtls")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="Employee_Id")
	private int eid;
	
	@Column(name = "Employee_Name")
	private String fullName;
	
	@Column(name = "User_Name")
	private String userName;
	
	@Column(name = "Email_Id")
	private String emailId;
	
	@Column(name = "Mobile_No")
	private long mobileNo;
	
	@Column(name = "Designation")
	private String designation;
	
	@Column(name = "Password")
	private String password;
	
	@Column(name = "Birth_Date")
	private String birthDate;
	
	@Column(name = "Salary")
	private double salary;
	
	@Column(name = "Gender")
	private String gender;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(String fullName, String userName, String emailId, long mobileNo, String designation,
			String password, String birthDate, double salary, String gender) {
		super();
		this.fullName = fullName;
		this.userName = userName;
		this.emailId = emailId;
		this.mobileNo = mobileNo;
		this.designation = designation;
		this.password = password;
		this.birthDate = birthDate;
		this.salary = salary;
		this.gender = gender;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", fullName=" + fullName + ", userName=" + userName + ", emailId=" + emailId
				+ ", mobileNo=" + mobileNo + ", designation=" + designation + ", password=" + password + ", birthDate="
				+ birthDate + ", salary=" + salary + ", gender=" + gender + "]";
	}
	
	
	
}
