
package com.hackerrank.api.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;


@Entity
public class Location implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Float lat;
    private Float lon;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "location_temperature")
    private List<Double> temperatures;

   
    public Location() {}
    
    

    
    public Location(Integer id, Float lat, Float lon, List<Double> temperatures) {
		this.id = id;
		this.lat = lat;
		this.lon = lon;
		this.temperatures = temperatures;
	}




	public Location(Float lat, Float lon, List<Double> temperatures) {
        this.lat = lat;
        this.lon = lon;
        this.temperatures = temperatures;
    }


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public Float getLat() {
		return lat;
	}


	public void setLat(Float lat) {
		this.lat = lat;
	}


	public Float getLon() {
		return lon;
	}


	public void setLon(Float lon) {
		this.lon = lon;
	}


	public List<Double> getTemperatures() {
		return temperatures;
	}


	public void setTemperatures(List<Double> temperatures) {
		this.temperatures = temperatures;
	}

	public static class Builder{
		private Integer id;
	    private Float lat;
	    private Float lon;
	    private List<Double> temperatures;
	    
	    public Builder id(Integer id) {
	    	this.id=id;
	    	return this;
	    }
	    
	    public Builder lat(Float lat) {
	    	this.lat = lat;
	    	return this;
	    }
	    
	    public Builder lon(Float lon) {
	    	this.lon = lon;
	    	return this;
	    }
	    
	    public Builder temperatures(List<Double> temperatures) {
	    	this.temperatures = temperatures;
	    	return this;
	    }
	    
	    public Location build() {
	    	return new Location(id,lat,lon,temperatures);
	    }

	}
    
	public static Builder builder() {
        return new Builder();
    }
   
  
}
