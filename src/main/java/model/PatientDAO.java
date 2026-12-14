package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class PatientDAO {

	public List<Patient> read(){
		List<Patient> ls=new LinkedList<>();
		Connection con=DBUtil.getConnection();
		
		try {
			PreparedStatement pst=con.prepareStatement("select * from patients");
			
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				Integer id=rs.getInt("ID");
				String fname=rs.getString("first_name");
				String lname=rs.getString("last_name");
				String gender=rs.getString("gender");
				Date dob_old=rs.getDate("DOB");
				LocalDate dob=dob_old.toLocalDate();
				String phone=rs.getString("phone");
				String email=rs.getString("email");
				String address=rs.getString("address");
				String blood_group=rs.getString("blood_group");
				Timestamp ts=rs.getTimestamp("reg_date");
				LocalDateTime reg_date=ts.toLocalDateTime();
				DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
				String reg_date_formatted=reg_date.format(formatter);
				
				Patient p=new Patient(id, fname, lname, gender, dob, phone, email, address, blood_group, reg_date_formatted);
				ls.add(p);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ls;
	}
	
	public int insert(Patient p) {
		int i=0;
		Connection con=DBUtil.getConnection();
		try {
			PreparedStatement pst=con.prepareStatement("insert into patients (first_name,last_name,gender,DOB,phone,email,address,blood_group,reg_date)values(?,?,?,?,?,?,?,?,?)");
			pst.setString(1, p.getFname());
			pst.setString(2, p.getLname());
			pst.setString(3, p.getGender());
			Date dob= Date.valueOf(p.getDob());
			pst.setDate(4, dob);
			pst.setString(5,p.getPhone());
			pst.setString(6, p.getEmail());
			pst.setString(7, p.getAddress());
			pst.setString(8, p.getBlood_group());
			Timestamp reg_date=Timestamp.valueOf(p.getReg_date());
			pst.setTimestamp(9, reg_date);
			i=pst.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}

	public int delete(Integer id) {
		int i=0;
		Connection con=DBUtil.getConnection();
		try {
			PreparedStatement pst=con.prepareStatement("delete from patients where ID=?");
			pst.setInt(1, id);
			i=pst.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return i;
	}

	public Patient readPatient(Integer id) {
		// TODO Auto-generated method stub
		Patient p=null;
		Connection con=DBUtil.getConnection();
		try {
			PreparedStatement pst=con.prepareStatement("select * from patients where ID=?");
			pst.setInt(1, id);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				Integer ID=rs.getInt("ID");
				String fname=rs.getString("first_name");
				String lname=rs.getString("last_name");
				String gender=rs.getString("gender");
				Date dob_old=rs.getDate("DOB");
				LocalDate dob=dob_old.toLocalDate();
				String phone=rs.getString("phone");
				String email=rs.getString("email");
				String address=rs.getString("address");
				String blood_group=rs.getString("blood_group");
				Timestamp ts=rs.getTimestamp("reg_date");
				LocalDateTime reg_date=ts.toLocalDateTime();
				
				p=new Patient(ID, fname, lname, gender, dob, phone, email, address, blood_group, reg_date);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return p;
	}

	public int update(Patient p) {
		// TODO Auto-generated method stub
		int i=0;
		Connection con=DBUtil.getConnection();
		
		try {
			PreparedStatement pst=con.prepareStatement("update patients set first_name=?,last_name=?,gender=?,DOB=?,phone=?,email=?,address=?,blood_group=?,reg_date=? where ID=?");
			pst.setString(1, p.getFname());
			pst.setString(2, p.getLname());
			pst.setString(3, p.getGender());
			Date dob= Date.valueOf(p.getDob());
			pst.setDate(4, dob);
			pst.setString(5,p.getPhone());
			pst.setString(6, p.getEmail());
			pst.setString(7, p.getAddress());
			pst.setString(8, p.getBlood_group());
			Timestamp reg_date=Timestamp.valueOf(p.getReg_date());
			pst.setTimestamp(9, reg_date);
			pst.setInt(10, p.getP_id());
			i=pst.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}

	public List<Patient> sort() {
		List<Patient> ls=new LinkedList<>();
		Connection con=DBUtil.getConnection();
		
		try {
			PreparedStatement pst=con.prepareStatement("select * from patients order by reg_date desc");
			
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				Integer id=rs.getInt("ID");
				String fname=rs.getString("first_name");
				String lname=rs.getString("last_name");
				String gender=rs.getString("gender");
				Date dob_old=rs.getDate("DOB");
				LocalDate dob=dob_old.toLocalDate();
				String phone=rs.getString("phone");
				String email=rs.getString("email");
				String address=rs.getString("address");
				String blood_group=rs.getString("blood_group");
				Timestamp ts=rs.getTimestamp("reg_date");
				LocalDateTime reg_date=ts.toLocalDateTime();
				DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
				String reg_date_formatted=reg_date.format(formatter);
				
				Patient p=new Patient(id, fname, lname, gender, dob, phone, email, address, blood_group, reg_date_formatted);
				ls.add(p);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ls;
	}

	public List<Patient> search(String s) {
		List<Patient> ls=new LinkedList<>();
		Connection con=DBUtil.getConnection();
		
		try {
			PreparedStatement pst=con.prepareStatement("select * from patients where first_name like ? or last_name like ?");
			pst.setString(1, s+"%");
			pst.setString(2, s+"%");
			
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				Integer id=rs.getInt("ID");
				String fname=rs.getString("first_name");
				String lname=rs.getString("last_name");
				String gender=rs.getString("gender");
				Date dob_old=rs.getDate("DOB");
				LocalDate dob=dob_old.toLocalDate();
				String phone=rs.getString("phone");
				String email=rs.getString("email");
				String address=rs.getString("address");
				String blood_group=rs.getString("blood_group");
				Timestamp ts=rs.getTimestamp("reg_date");
				LocalDateTime reg_date=ts.toLocalDateTime();
				DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
				String reg_date_formatted=reg_date.format(formatter);
				
				Patient p=new Patient(id, fname, lname, gender, dob, phone, email, address, blood_group, reg_date_formatted);
				ls.add(p);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ls;
	}

}
