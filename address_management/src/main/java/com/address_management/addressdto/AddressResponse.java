package com.address_management.addressdto;

import com.address_management.enums.AddressType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponse {
	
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
