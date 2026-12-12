package com.library.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.Bookdao;
import com.library.dto.BookDTO;
import com.library.entity.BookInformation;

@Service
public class BookService {
	@Autowired
	Bookdao bookdao;
	
	@Autowired
	ModelMapper mapper;
	
	public boolean addBookDetails(BookDTO bookDTO) {
		BookInformation bookInformation=mapper.map(bookDTO, BookInformation.class);
		BookInformation bookDetails=bookdao.insertBookDetails(bookInformation);
		if(bookDetails!=null) {
			return true;
		}
		else {
		return false;
		}
		
	}
	public List<BookInformation> getAllBookDetails() {
		return bookdao.findAllBookDetails();
	}
	
	public List<BookInformation> findBookDetailsByUsingTittleOrAuthorOrLanguageOrCategory(String filterrequest) {
		
		return bookdao.findByUsingTittleOrAuthorOrLanguageOrCategory(filterrequest);
	}
	
	

}
