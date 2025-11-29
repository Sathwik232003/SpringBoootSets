package com.hackerrank.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.io.Serializable;


@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
public class Vehicle implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String brand;
  private String type;
  private Integer cc;
  private String color;
  
  
	public Vehicle() {
	}


	public Vehicle(String brand, String type, Integer cc, String color) {
	super();
	this.brand = brand;
	this.type = type;
	this.cc = cc;
	this.color = color;
	}


	public Vehicle(Long id, String brand, String type, Integer cc, String color) {
		super();
		this.id = id;
		this.brand = brand;
		this.type = type;
		this.cc = cc;
		this.color = color;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getBrand() {
		return brand;
	}


	public void setBrand(String brand) {
		this.brand = brand;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public Integer getCc() {
		return cc;
	}


	public void setCc(Integer cc) {
		this.cc = cc;
	}


	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	@Override
	public String toString() {
		return "Vehicle [id=" + id + ", brand=" + brand + ", type=" + type + ", cc=" + cc + ", color=" + color + "]";
	}
	
	public static CreateBuilder builder() {
        return new CreateBuilder();
    }
 
    public static class CreateBuilder {
    	private Long id;
        private String brand;
        private String type;
        private Integer cc;
        private String color;
 
        private CreateBuilder() {}
        public CreateBuilder id(Long id) { this.id = id; return this; }
        public CreateBuilder brand(String brand) { this.brand = brand; return this; }
        public CreateBuilder type(String type) { this.type = type; return this; }
        public CreateBuilder cc(Integer cc) { this.cc = cc; return this; }
        public CreateBuilder color(String color) { this.color = color; return this; }
 
               public Vehicle build() {
                   Vehicle v = new Vehicle();
                   v.setId(id);
                   v.setBrand(brand);
                   v.setType(type);
                   v.setCc(cc);
                   v.setColor(color);
                   return v;
               }  
}
}