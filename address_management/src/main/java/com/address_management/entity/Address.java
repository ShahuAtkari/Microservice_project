package com.address_management.entity;

import com.address_management.enums.AddressType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long addressid;
	private Long studid;
	private String street;
	private String city;
	private String state;
	private String country;
	private Long pincode;
	
	@Enumerated(EnumType.STRING)
	private AddressType addresstype;

	
}
