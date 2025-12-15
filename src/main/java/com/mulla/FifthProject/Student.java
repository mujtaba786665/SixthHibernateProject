package com.mulla.FifthProject;


import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Student {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;
@Column
private String name;
@Column
private String email;
@Column
private String phone;
@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name="address_id", referencedColumnName="id")
Address address;
@Override
public String toString() {
	return "Student [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + "]";
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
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
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}
public Address getAddress() {
	return address;
}
public void setAddress(Address address) {
	this.address = address;
}
@Override
public int hashCode() {
	return Objects.hash(address, email, id, name, phone);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Student other = (Student) obj;
	return Objects.equals(address, other.address) && Objects.equals(email, other.email) && id == other.id
			&& Objects.equals(name, other.name) && Objects.equals(phone, other.phone);
}
public Student(String name, String email, String phone) {
	super();
	this.name = name;
	this.email = email;
	this.phone = phone;
}
public Student(int id, String name, String email, String phone, Address address) {
	super();
	this.id = id;
	this.name = name;
	this.email = email;
	this.phone = phone;
	this.address = address;
}
public Student() {
	super();
}

}

