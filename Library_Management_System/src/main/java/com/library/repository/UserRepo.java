package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.entity.UserInformation;

public interface UserRepo extends JpaRepository<UserInformation, Integer>
{
	
  boolean	existsByEmailidAndPassword(String emailid,String password);

}
