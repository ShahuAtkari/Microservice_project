package com.address_management.addressdto;

import java.util.List;

import com.address_management.enums.AddressType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTO {
	
	private Long studid;
	private List<AddressRequest> listaddress;

}
