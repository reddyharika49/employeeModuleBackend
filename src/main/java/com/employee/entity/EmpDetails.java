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
@Table(name="sce_emp_detl",schema="sce_employee")
public class EmpDetails {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int emp_detl_id;
	
	private String adhaar_name;
	
	private Date date_of_birth;
	
	private String emergency_ph_no;
	
	private String email;
	private String aadhar_num;
	private String pancard_num;
	private String specialization;
	 private int is_active;
	 private String status;
	 
	 private String adhaar_enrolment_num;
	 
	 private int passout_year;
	 
	 @ManyToOne
     @JoinColumn(name = "emp_id")
     private Employee employee_id;
	 
	 @ManyToOne
	    @JoinColumn(name = "blood_group_id")
	    private BloodGroup bloodGroup_id;
	 
	 @ManyToOne
     @JoinColumn(name = "caste_id")
     private Caste caste_id;
	 
	 @ManyToOne
     @JoinColumn(name = "religion_id")
     private Religion religion_id;
	 
	 @ManyToOne
     @JoinColumn(name = "marital_status_id")
     private MaritalStatus marital_status_id;
	 
	 @ManyToOne
     @JoinColumn(name = "emp_pf_esi_uan_info_id")
     private EmpPfDetails emp_pf_esi_uan_info_id;
	 
	 
	 
	
	
	

}
