package com.techmasters.student.Mgntsys.dtos;

import java.time.LocalDate;

public class StudentResponse {

    private Long id;
    private String fullName;
    private String email;
    private String className;
    private Integer rollNumber;
    private LocalDate admissionDate;

    public StudentResponse() {}

	public StudentResponse(Long id, String fullName, String email, String className, Integer rollNumber,
			LocalDate admissionDate) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.email = email;
		this.className = className;
		this.rollNumber = rollNumber;
		this.admissionDate = admissionDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public LocalDate getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(LocalDate admissionDate) {
		this.admissionDate = admissionDate;
	}

    
}
