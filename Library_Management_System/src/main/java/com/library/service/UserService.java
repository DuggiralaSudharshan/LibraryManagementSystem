package com.library.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.UserInformationdao;
import com.library.dto.UserInformationDTO;
import com.library.entity.UserInformation;

@Service
public class UserService {
	@Autowired
	UserInformationdao  userInformationdao;
	@Autowired
	ModelMapper mapper;
	
	public boolean  userRegistration(UserInformationDTO userInformationDTO) {
		
		UserInformation userInformation=mapper.map(userInformationDTO, UserInformation.class);
		UserInformation userDetails=userInformationdao.inserUserDetails(userInformation);
		if(userDetails!=null) {
			return true;
		}
		else {
			return false;
		}
	}
	
   public boolean userLogin(String emailid,String password) {
		return userInformationdao.selectUserDetailsByUsingEmailidAndPassword(emailid, password);
			
		}
	

}
