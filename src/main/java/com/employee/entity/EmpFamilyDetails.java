package com.employee.entity;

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
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sce_emp_family_detl",schema="sce_employee")
public class EmpFamilyDetails {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int emp_family_detl_id;
	
	private String first_name;
	private String last_name;
	private String occupation;
	private String nationality;
	 @ManyToOne
     @JoinColumn(name = "relation_id")
     private Relation relation_id;
	 
	 @ManyToOne
     @JoinColumn(name = "blood_group_id")
     private BloodGroup blood_group_id;
	 
	 @ManyToOne
     @JoinColumn(name = "emp_id")
     private Employee emp_id;
	 
	 
	 private String is_late;
	 

}
