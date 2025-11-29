
package com.hackerrank.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Negative;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.io.Serializable;

@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
public class Sale implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Product name is mandatory")
    private String productName;

    @Email(message="Invalid customer email")
    private String customerEmail;

    @Positive(message = "Value should not be negative")
    private Integer buyingPrice;

    @Positive(message = "Value should not be negative")
    private Integer sellingPrice;

  
    public Sale() {}


    public Sale(Long id, String productName, String customerEmail, Integer buyingPrice, Integer sellingPrice) {
        this.id = id;
        this.productName = productName;
        this.customerEmail = customerEmail;
        this.buyingPrice = buyingPrice;
        this.sellingPrice = sellingPrice;
    }

    // ✅ Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public Integer getBuyingPrice() {
        return buyingPrice;
    }

    public void setBuyingPrice(Integer buyingPrice) {
        this.buyingPrice = buyingPrice;
    }

    public Integer getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(Integer sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    // ✅ Builder pattern
    public static class Builder {
        private Long id;
        private String productName;
        private String customerEmail;
        private Integer buyingPrice;
        private Integer sellingPrice;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder customerEmail(String customerEmail) {
            this.customerEmail = customerEmail;
            return this;
        }

        public Builder buyingPrice(Integer buyingPrice) {
            this.buyingPrice = buyingPrice;
            return this;
        }

        public Builder sellingPrice(Integer sellingPrice) {
            this.sellingPrice = sellingPrice;
            return this;
        }

        public Sale build() {
            return new Sale(id, productName, customerEmail, buyingPrice, sellingPrice);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
