package com.address_management.serviceimpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.address_management.Exception.BadRequestException;
import com.address_management.Exception.CustomException;
import com.address_management.Exception.ResourceNotFoundException;
import com.address_management.addressdto.AddressDTO;
import com.address_management.addressdto.AddressRequest;
import com.address_management.addressdto.AddressResponse;
import com.address_management.addressdto.StudentDTO;
import com.address_management.client.StudentClient;
import com.address_management.entity.Address;
import com.address_management.repository.AddressRepository;
import com.address_management.service.AddressService;


@Service
public class AddressServiceImpl implements AddressService{

	
	private final AddressRepository addressrepository;
	
	private final ModelMapper  mapper;
	
	private final StudentClient studentclient;
	
	
	public AddressServiceImpl(AddressRepository addressrepository,ModelMapper  mapper,StudentClient studentclient)
	{
		this.addressrepository=addressrepository ;
		this.mapper=mapper;
		this.studentclient=studentclient;
	}
	
	@Override
	public AddressResponse SaveAddress(AddressRequest addressrequest) {

		StudentDTO studentdto=studentclient.getStudent(addressrequest.getStudid());
		Address add=mapper.map(addressrequest, Address.class);
		addressrepository.save(add);
		return mapper.map(add, AddressResponse.class);
	}

	@Override
	public AddressResponse UpdateAddress(Long addressid, AddressRequest addressrequest) {
		
		if(addressid==null || addressrequest.getAddressid()==null)
			throw new BadRequestException("Address id not found ");
		
		if(!addressid.equals(addressrequest.getAddressid()))
			throw new BadRequestException("Address id Missmatch ");
		
		addressrepository.findById(addressid).orElseThrow(()->new ResourceNotFoundException("Address id not found "));
		
		Address add=mapper.map(addressrequest, Address.class);
		Address addresp=addressrepository.save(add);
		return mapper.map(addresp, AddressResponse.class);
	}

	@Override
	public AddressResponse GetSingleAddress(Long addressid) {
		Address ss=addressrepository.findById(addressid).orElseThrow(()->new ResourceNotFoundException("Address id not found "));
		return mapper.map(ss, AddressResponse.class);
	}

	@Override
	public String DeleteAddress(Long addressId) {
		addressrepository.findById(addressId).orElseThrow(()->new ResourceNotFoundException("Address id not found "));
		addressrepository.deleteById(addressId);
		
		return "Address Deleted Successfully....";
	}

	@Override
	public List<Address> AddressList() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public StudentDTO getStudentandAddress(Long addressid,Long studid) {

		StudentDTO std=studentclient.getStudent(studid);
		
		if(std.getId()!=null)
		{	
		Address ss=addressrepository.findById(addressid).orElseThrow(()->new ResourceNotFoundException("Address id not found "+addressid));
		
		if(ss.getStudid().equals(std.getId()))
		{
			std.setAddress(ss);
		}
		else
		{
			throw new ResourceNotFoundException("Address not found for student id "+studid);
		}
		}
		return std;
		
	}
}

