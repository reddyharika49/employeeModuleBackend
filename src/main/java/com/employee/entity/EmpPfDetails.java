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
@Table(name="sce_emp_pf_esi_uan_info",schema="sce_employee")
public class EmpPfDetails {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int  emp_pf_esi_uan_info_id;
	private String pf_no;
	
	private Date pf_join_date;
	private  int pre_uan_no;
	private int uan_no;
	private int is_active;
	@ManyToOne
    @JoinColumn(name = "emp_id")
    private Employee employee_id;
	

}
