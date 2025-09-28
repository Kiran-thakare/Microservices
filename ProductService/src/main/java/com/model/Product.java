package com.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String productName;

	private String description;

	private Double price;

	private Integer stockQuantity;

	private Boolean inStock;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	@ManyToOne
	@JsonIgnore
	private Category category;
	
	
	@PrePersist
	@PreUpdate
	public void updateStockStatus() {
		this.inStock=this.stockQuantity!=null && this.stockQuantity>0;
		if(createdAt==null)createdAt=LocalDateTime.now();
		updatedAt=LocalDateTime.now();
	}

}
