package com.employee.entity;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="sce_exp_detl",schema="sce_employee")
public class EmpExperienceDetails {
	@Id
	   @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int emp_exp_detl_id;
	private String pre_organigation_name;
	private Date date_of_join;
	private Date date_of_leave;
	private String designation;
	private String leaving_reason;
	private String nature_of_duties;
	private String company_addr;
	private int gross_salary;
	private int is_active;
	private int pre_chaitanya_id;
	
	
	
	@ManyToOne
	@JoinColumn(name="emp_id")
	private Employee employee_id;
	
	
	

}
