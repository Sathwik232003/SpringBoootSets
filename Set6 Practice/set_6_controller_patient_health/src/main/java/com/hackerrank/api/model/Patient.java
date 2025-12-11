package com.hackerrank.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;

@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
public class Patient implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String country;
  private Integer active;
  private Integer death;
  private Integer recovered;
  
  
  
	public Patient() {}

	public Patient(Long id, String country, Integer active, Integer death, Integer recovered) {
		super();
		this.id = id;
		this.country = country;
		this.active = active;
		this.death = death;
		this.recovered = recovered;
	}

	public Patient(String country, Integer active, Integer death, Integer recovered) {
		super();
		this.country = country;
		this.active = active;
		this.death = death;
		this.recovered = recovered;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Integer getActive() {
		return active;
	}

	public void setActive(Integer active) {
		this.active = active;
	}

	public Integer getDeath() {
		return death;
	}

	public void setDeath(Integer death) {
		this.death = death;
	}

	public Integer getRecovered() {
		return recovered;
	}

	public void setRecovered(Integer recovered) {
		this.recovered = recovered;
	}


	@Override
	public String toString() {
	    return "ClassName{id=" + id + ", country='" + country + "', active=" + active + ", death=" + death + ", recovered=" + recovered + "}";
	}

	
	public static class Builder{
		 private Long id;
		 private String country;
		 private Integer active;
		 private Integer death;
		 private Integer recovered;
		 
		 public Builder id(Long id) {
			 this.id = id;
			 return this;
		 }
		 
		 public Builder country(String country) {
			 this.country = country;
			 return this;
		 }
		 
		 public Builder active(Integer active) {
			 this.active = active;
			 return this;
		 }
		 
		 public Builder death(Integer death) {
			 this.death = death;
			 return this;
		 }
		 public Builder recovered(Integer recovered) {
			 this.recovered = recovered;
			 return this;
		 }
		 
		 public Patient build() {
			 return new Patient(id,country,active,death,recovered);
		 }
	}
	
	public static Builder builder() {
        return new Builder();
    }
}