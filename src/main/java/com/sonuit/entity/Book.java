package com.sonuit.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity  //to represent the class as a entity class
@Table(name="Book_tbl")  //map this class with the db table
@Data  //for Lombok instead of writting getters and setters
public class Book {
	@Id
	private Integer id;
	private String name;
	private Double price;
}
