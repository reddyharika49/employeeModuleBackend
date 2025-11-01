package com.employee.entity;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="sce_emp",schema="sce_employee")
public class Employee {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int emp_id;
	private String first_name;
	private String last_name;
	private Date date_of_join;
	private  long primary_mobile_no;
	private String email;
	private int is_active;
	private String status;
	private int passout_year;
	private Date contract_start_date;
	private Date contract_end_date;
	
	 	@ManyToOne
	    @JoinColumn(name = "gender_id")
	    private Gender gender;
	 	
	 	 @ManyToOne
	     @JoinColumn(name = "reference_emp_id")
	     private Employee employee_reference;
	 	 
	 	@ManyToOne
	     @JoinColumn(name = "hired_by_emp_id")
	     private Employee employee_hired;
	 	
	 	@ManyToOne
	    @JoinColumn(name = "designation_id")
	    private Designation designation;
	 	
	 	@ManyToOne
	    @JoinColumn(name = "department_id")
	    private Department department;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "manager_id")
	     private Employee employee_manager_id;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "category_id")
	     private Category category;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "reporting_manager_id")
	     private Employee employee_reporting_id;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "emp_type_id")
	     private EmployeeType employee_type_id;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "qualification_id")
	     private Qualification qualification_id;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "emp_work_mode_id")
	     private WoringMode workingMode_id;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "replaced_by_emp_id")
	     private Employee employee_replaceby_id;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "join_type_id")
	     private JoiningAs join_type_id;
	 	
	 	@ManyToOne
	     @JoinColumn(name = "mode_of_hiring_id")
	     private ModeOfHiring modeOfHiring_id;
	 	
	 	@ManyToOne
	    @JoinColumn(name = "check_list_status_id")
	    private EmployeeCheckListStatus check_list_status_id;

}
