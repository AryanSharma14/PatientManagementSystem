package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Patient {
	private Integer p_id;
	private String fname;
	private String lname;
	private String gender;
	private LocalDate dob;
	private String phone;
	private String email;
	private String address;
	private String blood_group;
	private LocalDateTime reg_date;
	private String reg_date_formatted;
	
	public Patient(String fname, String lname, String gender, LocalDate dob, String phone, String email, String address,
			String blood_group, LocalDateTime reg_date) {
		super();
		this.fname = fname;
		this.lname = lname;
		this.gender = gender;
		this.dob = dob;
		this.phone = phone;
		this.email = email;
		this.address = address;
		this.blood_group = blood_group;
		this.reg_date = reg_date;
	}

	public Patient(Integer p_id, String fname, String lname, String gender, LocalDate dob, String phone, String email,
			String address, String blood_group, String reg_date_formatted) {
		super();
		this.p_id = p_id;
		this.fname = fname;
		this.lname = lname;
		this.gender = gender;
		this.dob = dob;
		this.phone = phone;
		this.email = email;
		this.address = address;
		this.blood_group = blood_group;
		this.reg_date_formatted = reg_date_formatted;
	}

	public Patient(Integer iD, String fname2, String lname2, String gender2, LocalDate dob2, String phone2,
			String email2, String address2, String blood_group2, LocalDateTime reg_date2) {
		super();
		p_id=iD;
		fname=fname2;
		lname=lname2;
		gender=gender2;
		dob=dob2;
		phone=phone2;
		email=email2;
		address=address2;
		blood_group=blood_group2;
		reg_date=reg_date2;
	}
	
	
}
