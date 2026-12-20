package my.muthu.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Student {
@Id
private int rno;
public int getRno() {
	return rno;
}
public void setRno(int rno) {
	this.rno = rno;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getGenter() {
	return genter;
}
public void setGenter(String genter) {
	this.genter = genter;
}
public String getTechnology() {
	return technology;
}
public void setTechnology(String technology) {
	this.technology = technology;
}
private String name;
private String genter;
private String technology;
public Student(int rno, String genter, String name, String technology) {
	
	this.rno = rno;
	this.genter = genter;
	this.name = name;
	this.technology = technology;
}
public Student() {
	
}

}
