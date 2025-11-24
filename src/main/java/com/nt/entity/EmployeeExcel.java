package com.nt.entity;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeExcel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long sno;
	
	private String emp_id;
	
	private String name;
	
	private String department;
	
	private Double salary;
	
	private Double experience_years;

	public Long getSno() {
		return sno;
	}

	public void setSno(Long sno) {
		this.sno = sno;
	}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepart(String department) {
		this.department = department;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public Double getExperience_years() {
		return experience_years;
	}

	public void setExperience_years(double experience_years) {
		this.experience_years = experience_years;
	}

	@Override
	public String toString() {
		return "EmployeeExcel [sno=" + sno + ", emp_id=" + emp_id + ", name=" + name + ", department=" + department
				+ ", salary=" + salary + ", experience_years=" + experience_years + "]";
	}

	
	
	
}
