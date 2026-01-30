package com.kodnest.MappingProjectTwoInHibernateonetoMany;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
 int id;
	
	@Column
 String sname;
	@Column
 String email;
	@Column
 int phone;
 
	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    List<Course> ref;
	
	
 public Student() {
   
 }
 public Student(int id, String sname, String email, int phone, List<Course> ref) {
	super();
	this.id = id;
	this.sname = sname;
	this.email = email;
	this.phone = phone;
	this.ref = ref;
 }
 public Student(String sname, String email, int phone) {
	    this.sname = sname;
	    this.email = email;
	    this.phone = phone;
	}

 public Student(String sname, String email, int phone, List<Course> ref) {
	super();
	this.sname = sname;
	this.email = email;
	this.phone = phone;
	this.ref = ref;
 }
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public String getSname() {
	return sname;
 }
 public void setSname(String sname) {
	this.sname = sname;
 }
 public String getEmail() {
	return email;
 }
 public void setEmail(String email) {
	this.email = email;
 }
 public int getPhone() {
	return phone;
 }
 public void setPhone(int phone) {
	this.phone = phone;
 }
 public List<Course> getRef() {
	return ref;
 }
 public void setRef(List<Course> ref) {
	this.ref = ref;
 }
 @Override
 public String toString() {
	return "Student [id=" + id + ", sname=" + sname + ", email=" + email + ", phone=" + phone + ", ref=" + ref + "]";
 }
 @Override
 public int hashCode() {
	return Objects.hash(email, id, phone, ref, sname);
 }
 @Override
 public boolean equals(Object obj) {
	if (this == obj) {
		return true;
	}
	if (obj == null) {
		return false;
	}
	if (getClass() != obj.getClass()) {
		return false;
	}
	Student other = (Student) obj;
	return Objects.equals(email, other.email) && id == other.id && phone == other.phone
			&& Objects.equals(ref, other.ref) && Objects.equals(sname, other.sname);
 }
 
 
 
}
