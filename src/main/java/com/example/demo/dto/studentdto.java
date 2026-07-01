package com.example.demo.dto;

import java.util.Arrays;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class studentdto {
	@NotNull(message = "Id is required")
	private Integer sid;
	@NotEmpty(message="name mandtaory")
	@Size(min=3, max=4)
	private String name;
	
	@NotEmpty(message="mail mandtaory")
	private String email;
	@NotNull
	@NotEmpty(message="gender mandtaory")
	private String gender;
	@NotNull
	@NotEmpty(message="please select course")
	private String course;
	@NotNull
	@NotEmpty(message="select ur desired time")
	private String[] timings;
	public Integer getSid() {
		return sid;
	}
	public void setSid(Integer sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String[] getTimings() {
		return timings;
	}
	public void setTimings(String[] timings) {
		this.timings = timings;
	}
	@Override
	public String toString() {
		return "studentdto [sid=" + sid + ", name=" + name + ", email=" + email + ", gender=" + gender + ", course="
				+ course + ", timings=" + Arrays.toString(timings) + "]";
	}
	

}
