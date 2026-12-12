package com.library.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.AdminInformation;
import com.library.entity.BookInformation;
import com.library.repository.BookRepo;

@Repository
public class Admindao {

	@Autowired
	BookRepo bookRepo;
	
//	public boolean findBookDetailsByUsingId(int id) {
//		try {
//			
//			BookInformation bookInformation=bookRepo.findById(id).get();
//			System.out.println(bookInformation);
//			return true;
//		} catch (Exception e) {
//			// TODO: handle exception
//			return false;
//		}
//		
//	}
}
