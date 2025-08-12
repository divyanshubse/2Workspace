package com.bansal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="person_data")
@Data
public class Person {
	
	@Id
	private Integer id;
	private String name;
	
	//to store image
	//it used to map large object data and to store this byte[] as a BLOB in the db.
	@Lob 
	 @Column(length = 100000)
	private byte[] image;


}
