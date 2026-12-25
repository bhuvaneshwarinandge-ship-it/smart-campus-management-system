package com.techmasters.student.Mgntsys.dtos;

import java.time.LocalDate;

public class StudentRequest {

    private String fullName;
    private String email;
    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private String parentContact;
    private String className;
    private Integer rollNumber;

    public StudentRequest() {}

	public StudentRequest(String fullName, String email, LocalDate dateOfBirth, String gender, String address,
			String parentContact, String className, Integer rollNumber) {
		super();
		this.fullName = fullName;
		this.email = email;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.address = address;
		this.parentContact = parentContact;
		this.className = className;
		this.rollNumber = rollNumber;
	}



	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getParentContact() {
		return parentContact;
	}

	public void setParentContact(String parentContact) {
		this.parentContact = parentContact;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public Integer getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(Integer rollNumber) {
		this.rollNumber = rollNumber;
	}

}
