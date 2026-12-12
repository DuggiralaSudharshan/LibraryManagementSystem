package com.library.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.UserInformation;
import com.library.repository.UserRepo;

@Repository
public class UserInformationdao {
	
	@Autowired
	UserRepo userRepo;
	
	public UserInformation inserUserDetails(UserInformation userInformation) {
		System.out.println(userRepo.getClass());
		
		return userRepo.save(userInformation);
	}
	
	public boolean selectUserDetailsByUsingEmailidAndPassword(String emailid,String password) {
		
	return	userRepo.existsByEmailidAndPassword(emailid, password);
	}

}
