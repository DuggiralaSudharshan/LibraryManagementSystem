package com.library.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.BookInformation;
import com.library.repository.BookRepo;

@Repository
public class Bookdao {
	@Autowired
	BookRepo bookRepo;
	
	public BookInformation insertBookDetails(BookInformation bookInformation) {
	
		return bookRepo.save(bookInformation);
	}
	
	public List<BookInformation> findAllBookDetails() {
		return bookRepo.findAll();
	}
	
	public List<BookInformation> findByUsingTittleOrAuthorOrLanguageOrCategory(String filterrequest) {
		
		return bookRepo.findByUsingTittleOrAuthorOrCategoryOrLanguage(filterrequest);
	}

}
